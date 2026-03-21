package com.z291.helloserver.controller; // 替换为你的实际包名
import com.z291.helloserver.entity.User;
import org.springframework.web.bind.annotation.*;

/**
 * 用户RESTful接口控制器
 * 根路径：/api/users
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    // 1. 查：根据ID获取用户信息 @PathVariable获取URL路径中的参数
    @GetMapping("/{id}") // 原文档是(id)，修正为{id}
    public String getUser(@PathVariable("id") Long id) {
        return "查询成功,正在返回ID为" + id + "的用户信息";
    }

    // 2. 增：新增用户 @RequestBody接收JSON格式的请求体
    @PostMapping
    public String createUser(@RequestBody User user) {
        return "新增成功,接收到用户:" + user.getName() + ",年龄:" + user.getAge();
    }

    // 3. 改：根据ID全量更新用户 组合@PathVariable和@RequestBody
    @PutMapping("/{id}")
    public String updateUser(@PathVariable("id") Long id, @RequestBody User user) { // 补全缺失的user参数
        return "更新成功,ID" + id + "的用户已修改为:" + user.getName();
    }

    // 4. 删：根据ID删除用户
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable("id") Long id) {
        return "删除成功,已移除ID为" + id + "的用户";
    }
}