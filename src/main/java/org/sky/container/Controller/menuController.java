package org.sky.container.Controller;

import org.sky.container.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.sky.container.entity.Menu;
import java.util.List;
import org.sky.container.server.MenuService;


@RestController
@RequestMapping("/menu")
public class menuController {
    @Autowired
    private MenuService menuService;
    @GetMapping("/list")
    public Result list(@RequestParam String roleId) {
        List list=menuService.lambdaQuery().like(Menu::getMenuRight,roleId).list();
        return Result.success(list);
    }

}
