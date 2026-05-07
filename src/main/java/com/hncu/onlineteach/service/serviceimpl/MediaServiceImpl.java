package com.hncu.onlineteach.service.serviceimpl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.lang.UUID;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.MD5;
import com.aliyuncs.exceptions.ClientException;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hncu.onlineteach.pojo.dto.MediaModifyDTO;
import com.hncu.onlineteach.pojo.dto.MediaPageQueryDTO;
import com.hncu.onlineteach.pojo.entity.Media;
import com.hncu.onlineteach.mapper.MediaMapper;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IMediaService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hncu.onlineteach.tools.MediaTools;
import com.hncu.onlineteach.tools.UserThreadLocal;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class MediaServiceImpl extends ServiceImpl<MediaMapper, Media> implements IMediaService {
    private final MediaTools mediaTools;

    @Override
    public Result<String> uploadMedia(MultipartFile file) {

        String md5;
        try {
            md5 = DigestUtils.md5DigestAsHex(file.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        Media byId = getById(md5);

        if (byId != null) return Result.Success("文件已存在",byId.getId());


        String bucketName = "onlin-teach";

        String objectName = "video/" + UUID.randomUUID() + file.getOriginalFilename();
        long fileLength = file.getSize();
        InputStream in;
        try {
            in = file.getInputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        long partSize = 100*1024 * 1024L;
        boolean b = mediaTools.uploadMedia(bucketName, objectName, fileLength, in, partSize);

        if (b) {
            log.info("上传成功");
        } else {
            log.info("上传失败");
            return Result.fail("上传文件失败");
        }
        Integer userId = UserThreadLocal.getUser().getId();
        Media media = new Media();
        media.setId(md5);
        media.setBucket(bucketName);
        media.setFileType(file.getContentType());
        media.setFilename(file.getOriginalFilename());
        media.setFileSize(fileLength);
        media.setFilePath(objectName);
        media.setAuditStatus(1);
        media.setCreateBy(userId);
        media.setCreateTime(LocalDateTime.now());


        boolean save = save(media);


        if (save) {

            log.info("保存media数据库数据成功");
            return Result.Success(media.getId());
        } else {
            log.info("保存media数据库数据失败");
            return Result.fail("保存media数据库数据失败");
        }

    }

    @Override
    public Result<String> getDownloadUrl(String id) {
        Media media = getById(id);

        String downloadUrl = mediaTools.getDownloadUrl(media.getBucket(), media.getFilePath(),new Date(new Date().getTime() +2*3600 * 1000L));

        return Result.Success(downloadUrl);
    }

    @Override
    public PageResult<Media> pageQueryMedia(MediaPageQueryDTO pageQueryDTO) {

        String filename = pageQueryDTO.getFilename();
        String fileType = pageQueryDTO.getFileType();
        Integer auditStatus = pageQueryDTO.getAuditStatus();
        long pageIndex = pageQueryDTO.getPageIndex();
        long pageSize = pageQueryDTO.getPageSize();

        Page<Media> mediaPage = new Page<>(pageIndex,pageSize);

        LambdaQueryWrapper<Media> queryWrapper = new LambdaQueryWrapper<Media>()
                .like(StrUtil.isNotBlank(filename), Media::getFilename, filename)
                .like(StrUtil.isNotBlank(fileType), Media::getFileType, fileType)
                .eq(auditStatus != null &&auditStatus != 0, Media::getAuditStatus, auditStatus);

        Page<Media> page = page(mediaPage, queryWrapper);

        PageResult<Media> mediaPageResult = new PageResult<>(pageIndex, pageSize, page.getTotal(), page.getRecords());

        return mediaPageResult;

    }

    @Override
    public Result<String> updateMedia(MediaModifyDTO modifyDTO) {
        if(modifyDTO.getId() == null) return  Result.fail("更新失败,id为空");

        Media media = new Media();
        media.setId(modifyDTO.getId());
        Integer auditStatus = modifyDTO.getAuditStatus();

        if( auditStatus!= null && auditStatus !=0) {
            media.setAuditStatus(auditStatus);
        }


        String filename = modifyDTO.getFilename();
        if(StrUtil.isNotBlank(filename)) {
            media.setFilename(filename);
        }


        String auditMind = modifyDTO.getAuditMind();
        if(StrUtil.isNotBlank(auditMind)) {
            media.setAuditMind(auditMind);
        }

        boolean b = updateById(media);


        if(b) {
            log.info("更新媒资成功，id:{}",media.getId());
            return Result.Success(media.getId());
        }else{
            log.error("更新媒资失败,media:{}",media);
            return Result.fail("更新媒资失败");

        }

    }

    @Override
    public Result<String> uploadImage(MultipartFile file)  {
        String md5;
        try {
            md5 = DigestUtils.md5DigestAsHex(file.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


        Media byId = getById(md5);

        if (byId != null) return Result.Success("文件已存在",byId.getFilePath());



        String bucketName = "online-public-image";

        String objectName = "image/" + UUID.randomUUID() + file.getOriginalFilename();
        long fileLength = file.getSize();
        InputStream in;
        try {
            in = file.getInputStream();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        boolean b = false;
        try {
            b = mediaTools.simpleUpload(bucketName, objectName, in);
        } catch (ClientException e) {
            throw new RuntimeException(e);
        }

        if (b) {
            log.info("上传成功");
        } else {
            log.info("上传失败");
            return Result.fail("上传文件失败");
        }


        StringBuilder stringBuilder = new StringBuilder("https://");
        stringBuilder
                .append(bucketName)
                .append(".")
                .append("oss-cn-guangzhou.aliyuncs.com")
                .append("/")
                .append(objectName);
        String filePath = stringBuilder.toString();


        Integer userId = UserThreadLocal.getUser().getId();
        Media media = new Media();
        media.setId(md5);
        media.setBucket(bucketName);
        media.setFileType(file.getContentType());
        media.setFilename(file.getOriginalFilename());
        media.setFileSize(fileLength);
        media.setFilePath(filePath);
        media.setAuditStatus(1);
        media.setCreateBy(userId);
        media.setCreateTime(LocalDateTime.now());


        boolean save = save(media);


        if (save) {

            log.info("保存media数据库数据成功");
            return Result.Success(media.getFilePath());
        } else {
            log.info("保存media数据库数据失败");
            return Result.fail("保存media数据库数据失败");
        }

    }

    @Override
    public PageResult<Media> pageQueryByUserId(MediaPageQueryDTO pageQueryDTO) {
        String filename = pageQueryDTO.getFilename();
        String fileType = pageQueryDTO.getFileType();
        Integer auditStatus = pageQueryDTO.getAuditStatus();
        Integer userId = UserThreadLocal.getUser().getId();
        long pageIndex = pageQueryDTO.getPageIndex();
        long pageSize = pageQueryDTO.getPageSize();

        Page<Media> mediaPage = new Page<>(pageIndex,pageSize);

        LambdaQueryWrapper<Media> queryWrapper = new LambdaQueryWrapper<Media>()
                .like(StrUtil.isNotBlank(filename), Media::getFilename, filename)
                .like(StrUtil.isNotBlank(fileType), Media::getFileType, fileType)
                .eq(auditStatus != null &&auditStatus != 0, Media::getAuditStatus, auditStatus)
                .eq(Media::getCreateBy,userId);

        Page<Media> page = page(mediaPage, queryWrapper);

        PageResult<Media> mediaPageResult = new PageResult<>(pageIndex, pageSize, page.getTotal(), page.getRecords());

        return mediaPageResult;

    }
}
