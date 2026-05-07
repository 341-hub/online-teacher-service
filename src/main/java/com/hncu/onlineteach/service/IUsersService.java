package com.hncu.onlineteach.service;

import com.hncu.onlineteach.pojo.dto.*;
import com.hncu.onlineteach.pojo.entity.Users;
import com.baomidou.mybatisplus.extension.service.IService;
import com.hncu.onlineteach.pojo.vo.PageResult;
import com.hncu.onlineteach.pojo.vo.Result;
import com.hncu.onlineteach.pojo.vo.UserVO;
import org.apache.catalina.User;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author luo
 * @since 2026-01-19
 */
public interface IUsersService extends IService<Users> {

    PageResult<Users> pageQuery(UserPageQueryDTO userPageQueryDTO);

    Result<Integer> updateUser(UserModifyDTO userModifyDTO);

    Result<Integer> saveUser(UserDTO userDTO);

    Result<Integer> updatePassword(UserModifyPasswordDTO passwordDTO);

    Result<Integer> updateStatus(UserModifyStatusDTO modifyStatusDTO);

}
