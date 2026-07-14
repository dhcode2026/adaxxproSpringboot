package com.adz.adzimpression.service.menu;

import com.adz.adzimpression.model.Menu;
import com.adz.adzimpression.payload.menu.ApiRequestMenu;
import com.adz.adzimpression.payload.menu.ApiResponseMenu;
import com.adz.adzimpression.payload.menu.InformationMenu;
import com.adz.adzimpression.payload.menu.MenuData;
import com.adz.adzimpression.repository.MenuRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuServiceImpl implements MenuService {

    private final MenuRepository menuRepository;
    public final ModelMapper modelMapper;
    public final AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseMenu getAllMenu() {

        List<InformationMenu> informationMenus=menuRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationMenus,"menu data fetched successfully");
    }

    @Override
    public ApiResponseMenu createMenu(ApiRequestMenu request, HttpServletRequest header) {

        Menu menu=modelMapper.map(request,Menu.class);
        Menu savedMenu=menuRepository.save(menu);
        auditLogService.auditlogsave("Menu",savedMenu.getMenuId(), Long.valueOf(header.getHeader("userId")),"Created",request);
        return buildResponse(201,List.of(mapToInfo(savedMenu)),"menu data created successfully");
    }


    private InformationMenu mapToInfo(Menu menu)
    {
        return modelMapper.map(menu, InformationMenu.class);
    }

    private ApiResponseMenu buildResponse(Integer status, List<InformationMenu> data, String message)
    {
        return new ApiResponseMenu(status,new MenuData(data==null? Collections.emptyList():data),message);
    }
}
