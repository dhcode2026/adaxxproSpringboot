package com.adz.adzimpression.payload.menu;

import com.adz.adzimpression.model.SubMenu;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationMenu implements Serializable {


    private Long MenuId;
    private String MenuName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Set<SubMenu> subMenu;

}
