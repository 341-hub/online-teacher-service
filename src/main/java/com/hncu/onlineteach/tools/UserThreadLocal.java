package com.hncu.onlineteach.tools;

import com.hncu.onlineteach.pojo.entity.Users;

public class UserThreadLocal {

    // 创建 ThreadLocal 对象，用于存储用户信息
    private static final ThreadLocal<Users> userThreadLocal = new ThreadLocal<>();

    /**
     * 存储用户信息
     * @param user 用户信息
     */
    public static void setUser(Users user) {
        userThreadLocal.set(user);
    }

    /**
     * 获取用户信息
     * @return 用户信息
     */
    public static Users getUser() {
        return userThreadLocal.get();
    }

    /**
     * 清理用户信息
     */
    public static void removeUser() {
        userThreadLocal.remove();
    }
}
