package com.adz.adzimpression.service.submenu;

import com.adz.adzimpression.payload.submenu.ApiRequestSubMenu;
import com.adz.adzimpression.payload.submenu.ApiResponseSubMenu;
import jakarta.servlet.http.HttpServletRequest;

public interface SubMenuService {
    ApiResponseSubMenu getAllSubMenu();

    ApiResponseSubMenu createSubMenu(ApiRequestSubMenu subMenu, HttpServletRequest header);
}
