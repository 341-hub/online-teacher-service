package com.hncu.onlineteach.service;

import com.hncu.onlineteach.pojo.entity.Category;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hncu.onlineteach.pojo.vo.CategoryVO;
import com.hncu.onlineteach.pojo.vo.Result;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author luo
 * @since 2026-02-28
 */
public interface ICategoryService extends IService<Category> {

    Result<CategoryVO> getCategorys();

    Result<Integer> saveCategory(Category category);

    boolean RecursionRemoveById(Integer id);
}
