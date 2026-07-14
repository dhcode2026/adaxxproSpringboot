package com.adz.adzimpression.service.assignrole;

import com.adz.adzimpression.payload.assignrole.ApiRequestAssignRole;
import com.adz.adzimpression.payload.assignrole.ApiResponseAssignRole;
import jakarta.servlet.http.HttpServletRequest;

public interface AssignRoleService {
    ApiResponseAssignRole getAllAssignRole();


    ApiResponseAssignRole getAssignRoleById(Long assignRoleId);

    ApiResponseAssignRole updateAssignRoleById(ApiRequestAssignRole request, HttpServletRequest header);

    ApiResponseAssignRole deleteAssignRoleById(Long assignRoleId,HttpServletRequest header);
}
