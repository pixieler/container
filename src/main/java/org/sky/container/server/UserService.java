package org.sky.container.server;

import com.baomidou.mybatisplus.extension.service.IService;

import org.sky.container.common.Pager;
import org.sky.container.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface  UserService extends IService<User> {

    List<User> listAll();

    Pager<User> findByPager(int pageSize, int pageNum);

    List<User> findByName(String name);
}
