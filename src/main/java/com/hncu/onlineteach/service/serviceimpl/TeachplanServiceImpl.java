package com.hncu.onlineteach.service.serviceimpl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import com.hncu.onlineteach.pojo.dto.CommentsModifyDTO;
import com.hncu.onlineteach.pojo.dto.TeachplanDTO;
import com.hncu.onlineteach.pojo.dto.TeachplanModifyDTO;
import com.hncu.onlineteach.pojo.entity.Teachplan;
import com.hncu.onlineteach.mapper.TeachplanMapper;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.pojo.vo.TeachplanVO;
import com.hncu.onlineteach.service.ITeachplanService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
public class TeachplanServiceImpl extends ServiceImpl<TeachplanMapper, Teachplan> implements ITeachplanService {
    private final TeachplanMapper teachplanMapper;
    @Override
    public Result<Integer> saveTeachplan(TeachplanDTO teachplanDTO) {
        Teachplan teachplan = BeanUtil.copyProperties(teachplanDTO, Teachplan.class);
        teachplan.setCreateTime(LocalDateTime.now());
        boolean save = save(teachplan);
        if(save) {
            log.info("保存教学计划成功，id:{}",teachplan.getId());
            return Result.Success(teachplan.getId());
        }else{
            log.error("保存教学计划失败,audit:{}",teachplan);
            return Result.fail("保存教学计划失败");

        }

    }

    @Override
    public Result<TeachplanVO> queryByCourseId(Integer courseId) {

//        List<Teachplan> teachplanList = query().eq("course_id", courseId).list();
        List<TeachplanVO> teachplanVOS = teachplanMapper.selectByCourseId(courseId);
//        List<TeachplanVO> teachplanVOS = BeanUtil.copyToList(teachplanList, TeachplanVO.class);

        Map<Integer, TeachplanVO> teachplanMap = teachplanVOS.stream()
                .filter(item->item.getParentId() !=0)
                .collect(Collectors.toMap(TeachplanVO::getId, value -> value));

        Teachplan teachplan = query().eq("course_id", courseId).eq("parent_id", 0).one();
        if(teachplan == null) return Result.fail("该课程还没有课程计划");

        TeachplanVO root = BeanUtil.copyProperties(teachplan, TeachplanVO.class);

        teachplanMap.forEach(
                (key,value) ->{
                    if(value.getParentId().intValue() == root.getId()) {
                        if(root.getList() == null) {
                            root.setList(new ArrayList<>());
                        }
                        root.getList().add(value);

                    }
                    if(teachplanMap.get(value.getParentId()) != null) {
                        TeachplanVO parent = teachplanMap.get(value.getParentId());
                        if(parent.getList() == null) {
                            parent.setList(new ArrayList<>());
                        }
                        parent.getList().add(value);
                    }

                }

        );

        return Result.Success(root);
    }

    @Override
    public Result<Integer> updateTeachplan(TeachplanModifyDTO modifyDTO) {
       Teachplan teachplan = new Teachplan();


       if(StrUtil.isNotBlank(modifyDTO.getTitle())){
           teachplan.setTitle(modifyDTO.getTitle());
       }
       if(StrUtil.isNotBlank(modifyDTO.getDetail())) {
           teachplan.setDetail(modifyDTO.getDetail());
       }
       teachplan.setId(modifyDTO.getId());

        boolean b = updateById(teachplan);
        if(b) {
            log.info("更新教学计划成功，id:{}",teachplan.getId());
            return Result.Success(teachplan.getId());
        }else{
            log.error("更新教学计划失败,teachplan:{}",teachplan);
            return Result.fail("更新教学计划失败");

        }
    }

    @Override
    public boolean RecursionRemoveById(Integer id) {
        ArrayList<Integer> ids = new ArrayList<>(query().eq("parent_id", id).list().stream().map(Teachplan::getId).toList());
        ids.add(id);

        int i = teachplanMapper.deleteByIds(ids);
        return i>0;
    }
}
