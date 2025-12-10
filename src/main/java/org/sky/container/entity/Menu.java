package org.sky.container.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Menu {
        @Id
        @TableId(value = "id")
        private int id;
        private String menuCode;
        private String menuName;
        private String menuLeve;
        private String menuParentCode;
        private String menuClick;
        private String menuRight;
        private String menuComponent;
        private String menuIcon;

}
