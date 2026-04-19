package com.z291.helloserver.service.impl;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.z291.helloserver.common.Result;
import com.z291.helloserver.common.ResultCode;
import com.z291.helloserver.dto.UserDTO;
import com.z291.helloserver.entity.User;
import com.z291.helloserver.entity.UserInfo;
import com.z291.helloserver.mapper.UserInfoMapper;
import com.z291.helloserver.mapper.UserMapper;
import com.z291.helloserver.service.UserService;
import com.z291.helloserver.vo.UserDetailVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private UserInfoMapper userInfoMapper;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    private static final String KEY = "user:detail:";

    // 注册
    @Override
    public Result<String> register(UserDTO userDTO) {
        LambdaQueryWrapper<User> qw = new LambdaQueryWrapper<>();
        qw.eq(User::getUsername, userDTO.getUsername());
        if (userMapper.selectOne(qw) != null) {
            return Result.error(ResultCode.USER_HAS_EXISTED);
        }
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        userMapper.insert(user);
        return Result.success("注册成功");
    }

    // 登录
    @Override
    public Result<String> login(UserDTO userDTO) {
        LambdaQueryWrapper<User> qw = new LambdaQueryWrapper<>();
        qw.eq(User::getUsername, userDTO.getUsername());
        User user = userMapper.selectOne(qw);
        if (user == null) return Result.error(ResultCode.USER_NOT_EXIST);
        if (!user.getPassword().equals(userDTO.getPassword())) return Result.error(ResultCode.PASSWORD_ERROR);
        return Result.success("登录成功");
    }

    // 根据ID查
    @Override
    public Result getUserById(Long id) {
        User user = userMapper.selectById(id);
        if (user == null) return Result.error(ResultCode.USER_NOT_EXIST);
        return Result.success(user);
    }

    // 分页
    @Override
    public Result<Object> getUserPage(Integer pageNum, Integer pageSize) {
        Page<User> page = new Page<>(pageNum, pageSize);
        return Result.success(userMapper.selectPage(page, null));
    }

    // ===================== 缓存核心代码 =====================

    // 查询详情 → 先查缓存 → 没有就查数据库 → 写入缓存
    @Override
    public Result<UserDetailVO> getUserDetail(Long userId) {
        String cacheKey = KEY + userId;

        // 查Redis
        String json = stringRedisTemplate.opsForValue().get(cacheKey);
        if (json != null) {
            return Result.success(JSONUtil.toBean(json, UserDetailVO.class));
        }

        // 查数据库
        UserDetailVO vo = userInfoMapper.getUserDetail(userId);
        if (vo == null) return Result.error(ResultCode.USER_NOT_EXIST);

        // 写入缓存
        stringRedisTemplate.opsForValue().set(cacheKey, JSONUtil.toJsonStr(vo), 10, TimeUnit.MINUTES);
        return Result.success(vo);
    }

    // 更新 → 更数据库 → 删除缓存
    @Override
    @Transactional
    public Result<String> updateUserInfo(UserInfo userInfo) {
        if (userInfo.getUserId() == null) return Result.error(ResultCode.ERROR);

        // 更新数据库
        userInfoMapper.updateById(userInfo);

        // 删除缓存
        stringRedisTemplate.delete(KEY + userInfo.getUserId());

        return Result.success("更新成功");
    }

    // 删除用户 → 删数据库 → 删缓存
    @Override
    @Transactional
    public Result<String> deleteUser(Long userId) {
        userMapper.deleteById(userId);
        userInfoMapper.delete(new LambdaQueryWrapper<UserInfo>().eq(UserInfo::getUserId, userId));
        stringRedisTemplate.delete(KEY + userId);
        return Result.success("删除成功");
    }
}