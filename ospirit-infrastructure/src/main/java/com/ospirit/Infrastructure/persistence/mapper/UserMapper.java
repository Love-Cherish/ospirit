package com.ospirit.Infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ospirit.domain.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 用户 Mapper 接口
 * 继承 BaseMapper 获得基础 CRUD 能力
 * 自定义 SQL 方法在此声明，在 XML 中实现
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

    List<User> findAll();
}
