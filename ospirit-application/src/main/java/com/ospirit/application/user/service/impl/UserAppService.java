package com.ospirit.application.user.service.impl;

import com.ospirit.domain.common.exception.ApplicationException;
import com.ospirit.application.user.service.IUserAppService;
import com.ospirit.domain.entity.User;
import com.ospirit.domain.repository.UserRepository;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 用户服务实现类
 * 实现业务逻辑，调用 Repository 层进行数据访问
 */
@Service
public class UserAppService implements IUserAppService {

    @Resource
    private UserRepository userRepository;

    @Override
    public List<User> getUsersByAgeRange(Integer minAge, Integer maxAge) throws ApplicationException {
        return new ArrayList<>();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateUser(User user) throws ApplicationException{
        userRepository.updateUser(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addUser(User user) throws ApplicationException{
        userRepository.addUser(user);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteUser(Integer id) throws ApplicationException {
        userRepository.deleteUser(id);
    }
}
