package com.adz.adzimpression.service.manageuser;

import com.adz.adzimpression.payload.manageuser.ApiRequestManageUser;
import com.adz.adzimpression.payload.manageuser.ApiResponseManageUser;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Date;

public interface ManageUserService {
    ApiResponseManageUser getAllManageUser();

    ApiResponseManageUser createManageUser(ApiRequestManageUser apiRequestManageUser, HttpServletRequest header);

    ApiResponseManageUser getManageUserById(Long manageUsersId);

    ApiResponseManageUser updateManageUserById(Long manageUsersId, ApiRequestManageUser apiRequestManageUser , HttpServletRequest header);

    ApiResponseManageUser deleteManageUserById(Long manageUsersId, HttpServletRequest header);

    ApiResponseManageUser getBYDateRange(String range,Date startDate, Date endDate);

    ApiResponseManageUser updateStatus(Long manageUsersId, Integer status, HttpServletRequest header);
}
