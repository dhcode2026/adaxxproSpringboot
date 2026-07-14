package com.adz.adzimpression.service.role;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.AssignRole;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.model.Role;
import com.adz.adzimpression.payload.assignrole.ApiRequestAssignRole;
import com.adz.adzimpression.payload.role.*;
import com.adz.adzimpression.repository.AssignRoleRepository;
import com.adz.adzimpression.repository.MenuRepository;
import com.adz.adzimpression.repository.RoleRepository;
import com.adz.adzimpression.repository.SubMenuRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {


    private final RoleRepository roleRepository;
    private final ModelMapper modelMapper;
    private final AssignRoleRepository assignRoleRepository;
    private final AuditLogServiceImpl auditLogService;



    private InformationRole mapToInfo(Role role) {
        return modelMapper.map(role, InformationRole.class);
    }

    public ApiResponseRole buildResponse(Integer status, List<InformationRole> data, String message)
    {
        return new ApiResponseRole(status, new RoleData(data==null? Collections.emptyList():data), message);
    }

    @Override
    public ApiResponseRole getAllRole() {

       List<InformationRole> informationRoles=roleRepository.findAll()
               .stream().map(this::mapToInfo).toList();
       return buildResponse(200, informationRoles, "Success get all role");
    }

    @Override
    public ApiResponseRole createRole(ApiRequestRole request, HttpServletRequest httpServletRequest) {

        Role role=new Role();
        role.setRoleName(request.getRoleName());
        Role savedRole=roleRepository.save(role);

        role.setTenantType(roleRepository.getRoleName(Long.valueOf(httpServletRequest.getHeader("userId"))));

        List<Object[]> results = roleRepository.getMenuSubMenuMapping();

        List<AssignRole> list = new ArrayList<>();

        for (Object[] row : results) {

            Integer menuId = row[0] != null ? ((Number) row[0]).intValue() : null;
            Integer subMenuId = row[1] != null ? ((Number) row[1]).intValue() : null;


            AssignRole ar = new AssignRole();
            ar.setMenuId(menuId);
            ar.setSubMenuId(subMenuId);
            ar.setRoleId(Math.toIntExact(savedRole.getRoleId()));

            list.add(ar);
        }

        assignRoleRepository.saveAll(list);
        auditLogService.auditlogsave("Role",Long.valueOf(0), Long.valueOf(httpServletRequest.getHeader("userId")),"Created",request);

        return buildResponse(201,  Collections.singletonList(mapToInfo(savedRole)),"role created successfull");

    }

    @Override
    public ApiResponseRole getRoleById(Long roleId) {

        Role role=findByIdOrThrow(roleId);
        return buildResponse(200,  Collections.singletonList(mapToInfo(role)),"role get successfull");
    }

    @Override
    public ApiResponseRole updateRoleById(Long roleId, ApiRequestRole apiRequestRole,HttpServletRequest header) {

        Role role=findByIdOrThrow(roleId);
        role.setRoleName(apiRequestRole.getRoleName());
        Role savedRole=roleRepository.save(role);
        auditLogService.auditlogsave("Role",roleId, Long.valueOf(header.getHeader("userId")),"Updated",apiRequestRole);

        return buildResponse(200,  Collections.singletonList(mapToInfo(savedRole)),"role updated successfull");
    }

    @Override
    public ApiResponseRole deleteRoleById(Long roleId,HttpServletRequest header) {

        Role role=findByIdOrThrow(roleId);
        roleRepository.delete(role);
        auditLogService.auditlogsave("Role",roleId, Long.valueOf(header.getHeader("userId")),"Updated",roleId);

        return buildResponse(200,  Collections.singletonList(mapToInfo(role)),"role delete successfull");
    }

    @Override
    public List<AccessRoleRecordDTO> getAccessRoleRecord(ApiRequestAssignRole request) {

        return roleRepository.findAllAccessRole(request.getRoleId());
    }

    private Role findByIdOrThrow(Long roleId)
    {
        return roleRepository.findById(roleId)
                .orElseThrow(()->new ResourceNotFoundException(404, ResourceType.ROLE,"role not found"));
    }
}