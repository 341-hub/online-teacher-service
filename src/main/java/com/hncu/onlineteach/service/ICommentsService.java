package com.hncu.onlineteach.service;

import com.hncu.onlineteach.pojo.dto.CommentDTO;
import com.hncu.onlineteach.pojo.dto.CommentsModifyDTO;
import com.hncu.onlineteach.pojo.dto.CommentsPageQuery;
import com.hncu.onlineteach.pojo.entity.Comments;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hncu.onlineteach.pojo.vo.CommentVO;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
public interface ICommentsService extends IService<Comments> {

    Result<Integer> saveComments(CommentDTO commentDTO);

    Result<PageResult<Comments>> queryByCourseId(CommentsPageQuery commentsPageQuery);

    Result<Integer> updateComments(CommentsModifyDTO commentsModifyDTO);

    PageResult<CommentVO> pageQuery(CommentsPageQuery commentsPageQuery);
}
