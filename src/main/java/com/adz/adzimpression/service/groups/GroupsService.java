package com.adz.adzimpression.service.groups;

import com.adz.adzimpression.payload.groups.ApiRequestGroups;
import com.adz.adzimpression.payload.groups.ApiResponseGroups;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Date;

public interface GroupsService {
    ApiResponseGroups getAllGroup();

    ApiResponseGroups createGroups(Long brandId, ApiRequestGroups apiRequestGroups, HttpServletRequest header);

    ApiResponseGroups updateGroupById(Long groupId, ApiRequestGroups apiRequestGroups,HttpServletRequest header);

    ApiResponseGroups getGroupById(Long groupId);

    ApiResponseGroups deleteGroupById(Long groupId,HttpServletRequest header);

    ApiResponseGroups getBYDateRange(Long brandId,String range,Date startDate, Date endDate);

    ApiResponseGroups updateStatus(Long groupId, Integer status,HttpServletRequest header);

    ApiResponseGroups searchGroup(String name);

    ApiResponseGroups getGroupByBrandId(Long brandId);

    ApiResponseGroups getStatusNotAchieved();

    ApiResponseGroups getStatus(Integer status);
}
