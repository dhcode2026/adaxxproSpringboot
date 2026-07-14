package com.adz.adzimpression.payload.submenu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SubMenuData implements Serializable {

    private List<InformationSubMenu> informationSubMenus;

}
