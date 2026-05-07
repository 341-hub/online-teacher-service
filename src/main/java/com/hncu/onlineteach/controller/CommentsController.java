package com.hncu.onlineteach.controller;


import com.hncu.onlineteach.pojo.dto.CommentDTO;
import com.hncu.onlineteach.pojo.dto.CommentsModifyDTO;
import com.hncu.onlineteach.pojo.dto.CommentsPageQuery;
import com.hncu.onlineteach.pojo.entity.Comments;
import com.hncu.onlineteach.pojo.vo.CommentVO;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.ICommentsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
@RestController
@RequestMapping("/comments")
@Tag(name = "评论管理")
@RequiredArgsConstructor
@Slf4j
public class CommentsController {
    private final ICommentsService commentsService;
    @PostMapping("/add")
    @Operation(summary = "添加评论")
    public Result<Integer> addComments(@RequestBody CommentDTO commentDTO) {
        return commentsService.saveComments(commentDTO);
    }

    @PostMapping("/page-query")
    @Operation(summary = "根据课程id分页查询评论")
    public Result<PageResult<Comments>> queryByCourseId (@RequestBody CommentsPageQuery commentsPageQuery) {
        return commentsService.queryByCourseId(commentsPageQuery);
    }

    @Operation(summary = "根据id删除评论")
    @DeleteMapping("/remove-by-id/{id}")
    public Result<Integer> removeComments( @PathVariable Integer id) {
        boolean b = commentsService.removeById(id);

        if(b) {
            log.info("删除评论成功，id:{}",id);
            return Result.Success(id);
        }else{
            log.error("删除评论失败,id:{}",id);
            return Result.fail("删除评论失败");
        }
    }

    @Operation(summary = "修改评论")
    @PutMapping("/modify")
    public Result<Integer> modifyComments(@RequestBody CommentsModifyDTO commentsModifyDTO) {
      return commentsService.updateComments(commentsModifyDTO);
    }


    @PostMapping("/page-query-all")
    @Operation(summary = "分页查询评论")
    public PageResult<CommentVO> pageQuery(@RequestBody CommentsPageQuery commentsPageQuery) {
        return commentsService.pageQuery(commentsPageQuery);
    }


}
