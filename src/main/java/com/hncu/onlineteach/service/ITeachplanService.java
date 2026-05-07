package com.hncu.onlineteach.service;

import com.hncu.onlineteach.pojo.dto.CommentsModifyDTO;
import com.hncu.onlineteach.pojo.dto.TeachplanDTO;
import com.hncu.onlineteach.pojo.dto.TeachplanModifyDTO;
import com.hncu.onlineteach.pojo.entity.Teachplan;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.pojo.vo.TeachplanVO;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
public interface ITeachplanService extends IService<Teachplan> {

    Result<Integer> saveTeachplan(TeachplanDTO teachplanDTO);

    Result<TeachplanVO> queryByCourseId(Integer courseId);

    Result<Integer> updateTeachplan(TeachplanModifyDTO teachplanModifyDTO);

    boolean RecursionRemoveById(Integer id);
}
