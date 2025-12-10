package org.sky.container.Controller;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.sky.container.common.Pager;
import org.sky.container.common.Result;
import org.sky.container.entity.Menu;
import org.sky.container.entity.User;
import org.sky.container.server.MenuService;
import org.sky.container.server.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private MenuService menuService;

    @GetMapping
    public String hello() {
        return "hello container";
    }

    @GetMapping("/list")
    public List<User> list() {
        return userService.listAll();
    }

    /**
     * 新增员工
     *
     * @param user
     * @return
     */
    @PostMapping("/save")
    public Result save(@RequestBody User user) {
        log.info("增加的用户{}",user);
        return userService.save(user)?Result.success():Result.fail();
    }

    /**o
     * 修改员工
     *
     * @param user
     * @return
     */

    /**
     * 新增或修改
     */
    @PostMapping("/update")
    public Result update(@RequestBody User user) {
        return userService.updateById(user) ? Result.success() : Result.fail();
    }
    @GetMapping("/delete")
    public Result delete(@RequestParam Integer id) {

        return userService.removeById(id)? Result.success() : Result.fail();
    }

    /**
     * 模糊匹配查询
     * @param user
     * @return
     */
    @PostMapping("/listP")
    public Result listp(@RequestBody User user) {
        LambdaQueryWrapper<User> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotBlank(user.getName())) {
            lambdaQueryWrapper.eq(User::getName, user.getName());
        }

        return Result.success(userService.list(lambdaQueryWrapper));
    }

    /**
     * 分页查询
     * @param userPager
     * @return
     */

    @PostMapping("/listPage")
    public Result listPage(@RequestBody Pager<User> userPager) {
        log.info("{}", userPager);
        Pager<User> pager = userService.findByPager(userPager.getPageSize(), userPager.getPageNum());
        pager.setPageNum(userPager.getPageNum());
        pager.setPageSize(userPager.getPageSize());
        List<User> userList = pager.getRows();
        return Result.success(userList, pager.getTotal());
    }

    @PostMapping("/findByName")
    public Result find(@RequestBody HashMap<String, Object> map) {
        String name = (String) map.get("name");
        List<User> userList = userService.findByName(name);
        Pager<User> pager = new Pager<>();
        pager.setRows(userList);
        pager.setTotal(userList.size());
        return Result.success(userList, pager.getTotal());
    }

    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        List list = userService.lambdaQuery()
                .eq(User::getNo, user.getNo())
                .eq(User::getPassword, user.getPassword()).list();

        if(list.size()>0){
            User user1= (User) list.get(0);
            List menuList= menuService.lambdaQuery().like(Menu::getMenuRight,user1.getRoleId()).list();
            HashMap res=new HashMap();
            res.put("user",user1);
            res.put("menu",menuList);
            return Result.success(res);
        }
        return Result.fail();
    }
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        // 检查用户名是否已经存在
        List list = userService.lambdaQuery()
                .eq(User::getNo, user.getNo()).list();
        if (list.size() > 0) {
            return Result.fail();
        }
        // 如果用户没有提供用户名，生成一个默认的用户名
        if (user.getName() == null || user.getName().isEmpty()) {
            String defaultName = UUID.randomUUID().toString().substring(0, 8);
            user.setName(defaultName);
        }

        // 保存用户信息到数据库
        boolean saveResult = userService.save(user);
        return saveResult ? Result.success() : Result.fail();
    }

}
