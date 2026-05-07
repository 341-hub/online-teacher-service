package com.hncu.onlineteach.mapper;

import com.hncu.onlineteach.pojo.entity.Category;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author luo
 * @since 2026-02-28
 */
public interface CategoryMapper extends BaseMapper<Category> {


    @Select("select id, parent_id, name from category")
    List<Category> selectAll();

    @Select("select id from category where parent_id = ${categoryId}")
    List<Integer> selectIdByParentId(Integer categoryId);
}
