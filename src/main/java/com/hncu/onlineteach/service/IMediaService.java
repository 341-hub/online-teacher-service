package com.hncu.onlineteach.service;

import com.hncu.onlineteach.pojo.dto.MediaModifyDTO;
import com.hncu.onlineteach.pojo.dto.MediaPageQueryDTO;
import com.hncu.onlineteach.pojo.entity.Media;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
public interface IMediaService extends IService<Media> {

    Result<String> uploadMedia(MultipartFile file);

    Result<String> getDownloadUrl(String id);

    PageResult<Media> pageQueryMedia(MediaPageQueryDTO pageQueryDTO);

    Result<String> updateMedia(MediaModifyDTO modifyDTO);

    Result<String> uploadImage(MultipartFile file);

    PageResult<Media> pageQueryByUserId(MediaPageQueryDTO pageQueryDTO);
}
