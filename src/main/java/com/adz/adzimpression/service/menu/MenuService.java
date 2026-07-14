package com.adz.adzimpression.service.menu;

import com.adz.adzimpression.payload.menu.ApiRequestMenu;
import com.adz.adzimpression.payload.menu.ApiResponseMenu;
import jakarta.servlet.http.HttpServletRequest;

public interface MenuService {
    ApiResponseMenu getAllMenu();

    ApiResponseMenu createMenu(ApiRequestMenu menu, HttpServletRequest header);
}
