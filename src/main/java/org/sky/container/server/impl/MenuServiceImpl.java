package org.sky.container.server.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.sky.container.entity.Menu;
import org.sky.container.mapper.MenuMapper;
import org.sky.container.server.MenuService;
import org.springframework.stereotype.Service;

@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements MenuService {
}
