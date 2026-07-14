package com.adz.adzimpression.service.submenu;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Menu;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.model.SubMenu;
import com.adz.adzimpression.payload.submenu.ApiRequestSubMenu;
import com.adz.adzimpression.payload.submenu.ApiResponseSubMenu;
import com.adz.adzimpression.payload.submenu.InformationSubMenu;
import com.adz.adzimpression.payload.submenu.SubMenuData;
import com.adz.adzimpression.repository.MenuRepository;
import com.adz.adzimpression.repository.SubMenuRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SubMenuServiceImpl implements SubMenuService {

    private final SubMenuRepository subMenuRepository;
    private final MenuRepository menuRepository;
    private final ModelMapper modelMapper;
    private final AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseSubMenu getAllSubMenu() {

        List<InformationSubMenu> informationSubMenus=subMenuRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationSubMenus,"SubMenu data fetched successfully");
    }

    @Override
    public ApiResponseSubMenu createSubMenu(ApiRequestSubMenu request, HttpServletRequest header) {

        Menu menu=menuRepository.findById(request.getMenuId())
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.MENU,"Menu not found"));

        SubMenu subMenu=modelMapper.map(request,SubMenu.class);
        subMenu.setMenu(menu);
        SubMenu savedSubMenu=subMenuRepository.save(subMenu);
        auditLogService.auditlogsave("Submenu",savedSubMenu.getSubMenuId(), Long.valueOf(header.getHeader("userId")),"Created",request);
        return buildResponse(201,List.of(mapToInfo(savedSubMenu)),"SubMenu data created successfully");
    }


    private InformationSubMenu mapToInfo(SubMenu subMenu)
    {
        return modelMapper.map(subMenu, InformationSubMenu.class);
    }

    private ApiResponseSubMenu buildResponse(Integer status, List<InformationSubMenu> data, String message)
    {
        return new ApiResponseSubMenu(status,new SubMenuData(data==null? Collections.emptyList():data),message);
    }
}
