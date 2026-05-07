package com.hncu.onlineteach.service.serviceimpl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hncu.onlineteach.pojo.dto.CommentDTO;
import com.hncu.onlineteach.pojo.dto.CommentsModifyDTO;
import com.hncu.onlineteach.pojo.dto.CommentsPageQuery;
import com.hncu.onlineteach.pojo.entity.Comments;
import com.hncu.onlineteach.mapper.CommentsMapper;
import com.hncu.onlineteach.pojo.vo.CommentVO;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.ICommentsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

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
public class CommentsServiceImpl extends ServiceImpl<CommentsMapper, Comments> implements ICommentsService {
    private final CommentsMapper commentsMapper;
    @Override
    public Result<Integer> saveComments(CommentDTO commentDTO) {
        Comments comments = BeanUtil.copyProperties(commentDTO, Comments.class);
        comments.setCreateTime(LocalDateTime.now());
        boolean save = save(comments);
        if(save) {
            log.info("保存评论成功，id:{}",comments.getId());
            return Result.Success(comments.getId());
        }else{
            log.error("保存评论失败,audit:{}",comments);
            return Result.fail("保存评论失败");

        }

    }

    @Override
    public Result<PageResult<Comments>> queryByCourseId(CommentsPageQuery commentsPageQuery) {
        long pageIndex = commentsPageQuery.getPageIndex();
        long pageSize = commentsPageQuery.getPageSize();
        Integer courseId = commentsPageQuery.getCourseId();

        Page<Comments> commentsPage = new Page<>(pageIndex, pageSize);
        LambdaQueryWrapper<Comments> queryWrapper = new LambdaQueryWrapper<Comments>()
                .eq(Comments::getCourseId, courseId);

        Page<Comments> page = page(commentsPage, queryWrapper);

        PageResult<Comments> pageResult = new PageResult<>(pageIndex,pageSize,page.getTotal(),page.getRecords());
        return Result.Success(pageResult);
    }

    @Override
    public Result<Integer> updateComments(CommentsModifyDTO commentsModifyDTO) {
        Comments comments = new Comments();
        comments.setId(commentsModifyDTO.getId());
        comments.setContent(commentsModifyDTO.getContent());

        boolean b = updateById(comments);
        if(b) {
            log.info("更改评论成功，id:{}",comments.getId());
            return Result.Success(comments.getId());
        }else{
            log.error("更改评论失败,audit:{}",comments);
            return Result.fail("更改评论失败");

        }

    }

    @Override
    public PageResult<CommentVO> pageQuery(CommentsPageQuery commentsPageQuery) {
        long pageIndex = commentsPageQuery.getPageIndex();
        long pageSize = commentsPageQuery.getPageSize();
        Integer courseId = commentsPageQuery.getCourseId();
        Integer userId = commentsPageQuery.getUserId();
        long offset = (pageIndex-1)*pageSize;

        List<CommentVO> commentVOS = commentsMapper.pageQuery(pageSize,offset,courseId,userId);
        
        // 创建查询条件来统计符合条件的总数
        LambdaQueryWrapper<Comments> countWrapper = new LambdaQueryWrapper<>();
        if (courseId != null && courseId != 0) {
            countWrapper.eq(Comments::getCourseId, courseId);
        }
        if (userId != null && userId != 0) {
            countWrapper.eq(Comments::getUserId, userId);
        }
        Long total = commentsMapper.selectCount(countWrapper);
        
        return new PageResult<>(pageIndex, pageSize, total, commentVOS);
    }
}
