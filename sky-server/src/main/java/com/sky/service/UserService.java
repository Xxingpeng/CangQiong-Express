package com.sky.service;

import com.sky.dto.UserLoginDTO;
import com.sky.entity.User;

/**
 * <p>
 *
 * </p>
 *
 * @author xingpeng
 * @since 2027/1/1 10:06
 */


public interface UserService {

    User wxLogin(UserLoginDTO userLoginDTO);

}
