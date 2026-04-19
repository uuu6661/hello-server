package com.z291.helloserver.service;

import com.z291.helloserver.common.Result;
import com.z291.helloserver.dto.UserDTO;
import com.z291.helloserver.entity.UserInfo;
import com.z291.helloserver.vo.UserDetailVO;

public interface UserService {
    Result<String> register(UserDTO userDTO);
    Result<String> login(UserDTO userDTO);
    Result getUserById(Long id);
    Result<Object> getUserPage(Integer pageNum, Integer pageSize);
    Result<UserDetailVO> getUserDetail(Long userId);
    Result<String> updateUserInfo(UserInfo userInfo);
    Result<String> deleteUser(Long userId);
}