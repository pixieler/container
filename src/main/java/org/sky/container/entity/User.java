package org.sky.container.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import jakarta.persistence.Column;
import jdk.jfr.DataAmount;
import lombok.Data;

@Data
public class User {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String no;
    private String name;
    private String password;
    private int sex;
    @TableField("role_id")
    private int roleId;
    private int age;
    private  String phone;
    @TableField("isValid")
    private String isValid;
}
