package org.sky.container.server.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import org.sky.container.common.Pager;
import org.sky.container.entity.User;
import org.sky.container.mapper.UserMapper;
import org.sky.container.server.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Autowired
    private UserMapper userMapper;
    @Override
    public List<User> listAll() {
        return userMapper.listAll();
    }

    @Override
    public Pager<User> findByPager(int pageSize, int pageNum) {
        Map<String, Object> params = new HashMap<>();
        params.put("pageSize", pageSize);
        params.put("pageNum", (pageNum - 1) * pageSize);
        Pager<User> pager = new Pager<>();
        List<User> list = userMapper.findByPager(params);
        pager.setRows(list);
        pager.setTotal(userMapper.count());
        return pager;
    }

    @Override
    public List<User> findByName(String name) {
        return userMapper.findByName(name);
    }


}
