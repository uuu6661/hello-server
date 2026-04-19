package com.z291.helloserver.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("user_info") // 和数据库表名 user_info 对应
public class UserInfo {

    // 主键id
    @TableId(type = IdType.AUTO)
    private Long id;
    // 关联用户主表id
    private Long userId;
    // 真实姓名
    private String realName;
    // 手机号
    private String phone;
    // 地址
    private String address;
}