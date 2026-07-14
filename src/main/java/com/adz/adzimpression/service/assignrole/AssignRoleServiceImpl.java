package com.adz.adzimpression.service.assignrole;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.*;
import com.adz.adzimpression.payload.assignrole.ApiRequestAssignRole;
import com.adz.adzimpression.payload.assignrole.ApiResponseAssignRole;
import com.adz.adzimpression.payload.assignrole.AssignRoleData;
import com.adz.adzimpression.payload.assignrole.InformationAssignRole;
import com.adz.adzimpression.repository.AssignRoleRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import com.sun.net.httpserver.HttpsServer;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AssignRoleServiceImpl implements AssignRoleService {

    private final AssignRoleRepository assignRoleRepository;
    private final ModelMapper mapper;
    private  final AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseAssignRole getAllAssignRole() {

        List<InformationAssignRole> informationAssignRoles=assignRoleRepository
                .findAll().stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationAssignRoles,"AssignRoleData fetched successfully");
    }


    @Override
    public ApiResponseAssignRole getAssignRoleById(Long assignRoleId) {

        AssignRole assignRole=findByIdOrThrow(assignRoleId);
        return buildResponse(200,List.of(mapToInfo(assignRole)),"AssignRoleData fetched successfully");
    }

    @Override
    public ApiResponseAssignRole updateAssignRoleById(ApiRequestAssignRole request, HttpServletRequest header) {

       List<AssignRole> assignRoleList=assignRoleRepository.findAllByRoleId(request.getRoleId());
       assignRoleRepository.deleteAll(assignRoleList);
      List<AssignRole> updatedAssignRole=assignRoleRepository.saveAll(request.getData());
      List<InformationAssignRole> informationAssignRoles=updatedAssignRole.stream()
              .map(this::mapToInfo).toList();
      auditLogService.auditlogsave("Assign Role", 0L,Long.valueOf(header.getHeader("userId")),"Updated",request);
        return buildResponse(200,informationAssignRoles,"AssignRoleData updated successfully");
    }

    @Override
    public ApiResponseAssignRole deleteAssignRoleById(Long assignRoleId,HttpServletRequest header) {

        AssignRole assignRole=findByIdOrThrow(assignRoleId);
        assignRoleRepository.delete(assignRole);
        auditLogService.auditlogsave("Assign Role", 0L,Long.valueOf(header.getHeader("userId")),"Deleted",assignRoleId);
        return buildResponse(200,List.of(),"AssignRoleData deleted successfully");
    }


    private InformationAssignRole mapToInfo(AssignRole assignRole)
    {
        return mapper.map(assignRole, InformationAssignRole.class);
    }

    private ApiResponseAssignRole buildResponse(Integer status, List<InformationAssignRole> data,String message)
    {
        return new ApiResponseAssignRole(status,new AssignRoleData(data==null? Collections.emptyList():data),message);
    }


    private AssignRole findByIdOrThrow(Long assignRoleId) {
        return assignRoleRepository.findById(assignRoleId)
                .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.ASSIGN_ROLE, "AssignRole not found"));
    }
}
