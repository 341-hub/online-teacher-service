package com.hncu.onlineteach.service.serviceimpl;

import cn.hutool.core.bean.BeanUtil;
import com.hncu.onlineteach.pojo.entity.Category;
import com.hncu.onlineteach.mapper.CategoryMapper;
import com.hncu.onlineteach.pojo.vo.CategoryVO;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.ICategoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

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
 * @since 2026-02-28
 */
@RequiredArgsConstructor
@Service
@Slf4j
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements ICategoryService {
    private final CategoryMapper categoryMapper;
    @Override
    public Result<CategoryVO> getCategorys() {

       List<Category> categoryList =  categoryMapper.selectAll();

        List<CategoryVO> categoryVOS = BeanUtil.copyToList(categoryList, CategoryVO.class);

        Map<Integer, CategoryVO> collect = categoryVOS.stream().collect(Collectors.toMap(CategoryVO::getId, value -> value));

        CategoryVO root = new CategoryVO();

        collect.forEach(
                (key,value) -> {
                    if(value.getParentId()==0) {
                        if(root.getList() == null) {
                            root.setList(new ArrayList<>());
                        }
                        root.getList().add(value);
                    }else {
                        CategoryVO parent = collect.get(value.getParentId());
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
    public Result<Integer> saveCategory(Category category) {
        boolean save = save(category);
        if(save) {
            log.info("保存分类成功，id:{}",category.getId());
            return Result.Success(category.getId());
        }else{
            log.error("保存分类失败,category:{}",category);
            return Result.fail("保存评论失败");

        }
    }

    @Override
    public boolean RecursionRemoveById(Integer id) {
        List<Integer> ids = new ArrayList<>(query().eq("parent_id", id).list().stream().map(Category::getId).toList());
        ids.add(id);

        int i = categoryMapper.deleteByIds(ids);
        return i > 0;


    }
}
