package com.hncu.onlineteach.mapper;

import com.hncu.onlineteach.pojo.entity.Teachplan;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hncu.onlineteach.pojo.vo.TeachplanVO;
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
public interface TeachplanMapper extends BaseMapper<Teachplan> {

    List<TeachplanVO> selectByCourseId(Integer courseId);
}
