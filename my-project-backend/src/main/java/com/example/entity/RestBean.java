package com.example.entity;

import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;

/**
 * 状态响应 Bean
 * 统一响应格式，用来封装和响应请求的状态、提示信息以及数据载荷。
 * 在前后端分离架构中，前端只需要 JSON 数据，不需要 HTML 页面。因此，我们需要覆盖 Spring Security 的默认处理逻辑，使用 RestBean 将结果包装成 JSON 返回给前端。
 * 使用记录类型，自动生成构造函数和 getter 方法等。
 */
public record RestBean<T>(int code, T data, String message) {

    // 构建带数据的成功响应
    // 默认将 code 设为 200（HTTP 标准成功状态码的业务映射）。
    // 传入具体的 data。
    // 默认消息为 "请求成功"。
    public static <T> RestBean<T> success(T data) {
        // 使用场景：登录成功返回 Token、查询用户信息成功返回 User 对象时调用。
        return new RestBean<>(200,data,"请求成功");
    }

    // 构建不带数据的成功响应
    public static <T> RestBean<T> success() {
        // 使用场景：只需要告诉前端操作成功，不需要返回具体内容时。例如：退出登录成功、修改密码成功、删除记录成功。
        // 直接调用 success(T data) 方法，但传入 null 作为数据。
        return success(null);
    }

    // 构建失败响应
    // 接收自定义的错误码 code（如 401, 403, 500）。
    // 数据 data 设为 null（出错了通常没有数据返回）。
    // 接收具体的错误描述 message。
    public static <T> RestBean<T> failure(int code, String message) {
        //使用场景：Spring Security 的各种 Handler 中。例如密码错误、Token 过期、没有权限等。
        return new RestBean<>(code, null, message);
    }

    //
    public static <T> RestBean<T> unauthorized(String message) {
        return failure(401, message);
    }

    public static <T> RestBean<T> forbidden(String message) {
        return failure(403, message);
    }

    //将结果包装成 JSON 返回给前端，这里需要在 pom.xml 中导入 fastjson2 依赖
    public String asJsonString() {
        return JSONObject.toJSONString(this, JSONWriter.Feature.WriteNulls);
    }
}
