package com.hncu.onlineteach.controller;


import com.hncu.onlineteach.pojo.dto.MediaModifyDTO;
import com.hncu.onlineteach.pojo.dto.MediaPageQueryDTO;
import com.hncu.onlineteach.pojo.dto.PageQuery;
import com.hncu.onlineteach.pojo.entity.Media;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.IMediaService;
import com.hncu.onlineteach.tools.MediaTools;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
@RestController
@RequestMapping("/media")
@Slf4j
@RequiredArgsConstructor
@Tag(name = "媒资管理")
public class MediaController {

    private final IMediaService mediaService;

    @PostMapping("/upload")
    @Operation(summary = "分片上传媒体文件")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<String> uploadMedia(@RequestParam("file") MultipartFile file) {
        return mediaService.uploadMedia(file);
    }


    @PostMapping("/upload/image")
    @Operation(summary = "上传图片")
    public  Result<String> uploadImage(@RequestParam("file") MultipartFile file) {
        return mediaService.uploadImage(file);
    }

    @GetMapping("/get-url/{id}")
    @Operation(summary = "根据id获取文件下载url")
    public Result<String> getDownloadUrl(@PathVariable("id") String id) {
        return mediaService.getDownloadUrl(id);
    }

    @PostMapping("/page-by-query")
    @Operation(summary = "分页查询媒体资源")
    public PageResult<Media> pageQueryMedia(@RequestBody MediaPageQueryDTO pageQueryDTO) {
        return mediaService.pageQueryMedia(pageQueryDTO);
    }

    @PutMapping("/modify")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<String> modifyMedia(@RequestBody MediaModifyDTO modifyDTO) {
        return mediaService.updateMedia(modifyDTO);
    }

    @PostMapping("/page-query-by-userId")
    @Operation(summary = "根据创建人id分页查询媒体资源")
    public PageResult<Media> pageQueryByUserId(@RequestBody MediaPageQueryDTO pageQueryDTO) {
        return mediaService.pageQueryByUserId(pageQueryDTO);
    }


    @DeleteMapping("/remove/{id}")
    @Operation(summary = "根据id删除媒资记录")
    @PreAuthorize("hasAnyRole('admin','teach')")
    public Result<String> removeById(@PathVariable String id) {
        boolean b = mediaService.removeById(id);
        if(b) {
            log.info("删除媒资成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除媒资失败,id:{}",id);
            return Result.fail("删除评论失败");
        }
    }


}
