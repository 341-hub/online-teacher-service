package com.hncu.onlineteach.mapper;

import com.hncu.onlineteach.pojo.entity.Comments;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hncu.onlineteach.pojo.vo.CommentVO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
@Mapper
public interface CommentsMapper extends BaseMapper<Comments> {

    List<CommentVO> pageQuery(long pageSize, long offset, Integer courseId, Integer userId);
}
