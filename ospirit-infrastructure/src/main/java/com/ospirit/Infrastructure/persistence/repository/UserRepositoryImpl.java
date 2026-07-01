package com.ospirit.Infrastructure.persistence.repository;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ospirit.Infrastructure.persistence.mapper.UserMapper;
import com.ospirit.domain.entity.User;
import com.ospirit.domain.repository.UserRepository;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 用户仓储实现类
 * 实现 UserRepository 接口，使用 MyBatis-Plus 进行数据访问
 */
@Repository
public class UserRepositoryImpl implements UserRepository {

    @Resource
    private UserMapper userMapper;
    @Override
    public List<User> findAll() {
        return userMapper.findAll();
    }

    @Override
    public Page<User> findAll(Page<User> page, User user) {
        // 2. 构建查询条件（按需加）
        LambdaQueryWrapper<User> wrapper = Wrappers.lambdaQuery();
        // 举例：按ID倒序
        wrapper.orderByDesc(User::getId);
        return userMapper.selectPage(page, wrapper);
    }

    @Override
    public int updateUser(User user) {
        return userMapper.updateById(user);
    }

    @Override
    public User findById(int userId) {
        return userMapper.selectById(userId);
    }

    @Override
    public int addUser(User user) {
        userMapper.insert(user);
        return 0;
    }

    @Override
    public int deleteUser(int userId) {
        userMapper.deleteById(userId);
        return 0;
    }
}
