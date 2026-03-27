package com.z291.helloserver.service;

import com.z291.helloserver.common.Result;
import com.z291.helloserver.dto.UserDTO;

public interface UserService {
    Result<String> register(UserDTO dto);
    Result<String> login(UserDTO dto);
}