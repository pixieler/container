package org.sky.container.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "storge")
public class Storage {
    @Id
    @TableId(value = "id")
    private Long id;
    @TableField("name")
    private String name;
    @TableField("remark")
    private String remark;
}
