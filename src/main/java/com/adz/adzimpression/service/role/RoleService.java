package com.adz.adzimpression.service.role;

import com.adz.adzimpression.payload.assignrole.ApiRequestAssignRole;
import com.adz.adzimpression.payload.role.AccessRoleRecordDTO;
import com.adz.adzimpression.payload.role.ApiRequestRole;
import com.adz.adzimpression.payload.role.ApiResponseRole;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public interface RoleService {
    ApiResponseRole getAllRole();

    ApiResponseRole createRole(ApiRequestRole apiRequestRole, HttpServletRequest httpServletRequest);

    ApiResponseRole getRoleById(Long roleId);

    ApiResponseRole updateRoleById(Long roleId, ApiRequestRole apiRequestRole,HttpServletRequest header);

    ApiResponseRole deleteRoleById(Long roleId,HttpServletRequest header);

    List<AccessRoleRecordDTO> getAccessRoleRecord(ApiRequestAssignRole request);
}
