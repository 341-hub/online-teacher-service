package com.hncu.onlineteach.tools;

import com.hncu.onlineteach.pojo.dto.CoursePageQueryDTO;
import com.hncu.onlineteach.pojo.entity.Course;
import com.hncu.onlineteach.pojo.vo.CategoryVO;
import com.hncu.onlineteach.pojo.vo.CourseDetailVO;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.service.ICategoryService;
import com.hncu.onlineteach.service.ICourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;


import java.util.List;

@Component
@RequiredArgsConstructor
public class CourseTools {
    private final ICourseService courseService;
    private final ICategoryService categoryService;

    /**
     * 分页查询
     * @param coursePageQueryDTO 分页参数
     * @return 查询结果
     */
    @Tool(description = "根据条件查询课程")
    public PageResult<CourseDetailVO> pageQuery(@ToolParam(description = "查询条件") CoursePageQueryDTO coursePageQueryDTO) {
        return courseService.pageQuery(coursePageQueryDTO);
    }

    @Tool(description = "根据课程id查询课程详情")
    public Result<CourseDetailVO> queryCourse(@ToolParam(description = "课程id") Integer id) {
        return courseService.getCourseDetailById(id);

    }


    @Tool(description = "根据分类id查找课程")
    public Result<List<Course>> queryByCategoryId(@ToolParam(description = "课程分类id") Integer categoryId) {
        return courseService.getByCategoryId(categoryId);

    }

    @Tool(description = "查询所有分类")
    public Result<CategoryVO> queryCategory() {
        return categoryService.getCategorys();

    }



}
