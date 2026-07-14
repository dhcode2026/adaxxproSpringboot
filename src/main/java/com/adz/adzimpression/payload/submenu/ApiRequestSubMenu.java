package com.adz.adzimpression.payload.submenu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestSubMenu {

    private String subMenuName;
    private Long menuId;
}
