package com.z291.helloserver.controller;

import com.z291.helloserver.common.Result;
import com.z291.helloserver.common.ResultCode;
import com.z291.helloserver.entity.User;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @GetMapping("/{id}")
    public Result<String> getUser(@PathVariable("id") Long id) {
        // 改用error()方法，文案不变
        if (id == null || id <= 0) {
            return Result.error(ResultCode.ERROR);
        }
        String result = "查询成功,正在返回ID为" + id + "的用户信息";
        return Result.success(result);
    }

    @PostMapping
    public Result<String> createUser(@RequestBody User user) {
        if (user == null || user.getName() == null || user.getName().trim().isEmpty()) {
            return Result.error(ResultCode.ERROR);
        }
        if (user.getAge() == null || user.getAge() <= 0 || user.getAge() > 150) {
            return Result.error(ResultCode.ERROR);
        }
        String result = "新增成功,接收到用户:" + user.getName() + ",年龄:" + user.getAge();
        return Result.success(result);
    }

    @PutMapping("/{id}")
    public Result<String> updateUser(@PathVariable("id") Long id, @RequestBody User user) {
        if (id == null || id <= 0) {
            return Result.error(ResultCode.ERROR);
        }
        if (user == null || user.getName() == null || user.getName().trim().isEmpty()) {
            return Result.error(ResultCode.ERROR);
        }
        String result = "更新成功,ID" + id + "的用户已修改为:" + user.getName();
        return Result.success(result);
    }

    @DeleteMapping("/{id}")
    public Result<String> deleteUser(@PathVariable("id") Long id) {
        if (id == null || id <= 0) {
            return Result.error(ResultCode.ERROR);
        }
        String result = "删除成功,已移除ID为" + id + "的用户";
        return Result.success(result);
    }
}