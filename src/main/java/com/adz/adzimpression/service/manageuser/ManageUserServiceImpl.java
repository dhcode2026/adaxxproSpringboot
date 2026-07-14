package com.adz.adzimpression.service.manageuser;

import com.adz.adzimpression.exception.ResourceAlreadyExistsException;
import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.ManageUsers;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.manageuser.ApiRequestManageUser;
import com.adz.adzimpression.payload.manageuser.ApiResponseManageUser;
import com.adz.adzimpression.payload.manageuser.InformationManagerUser;
import com.adz.adzimpression.payload.manageuser.ManageUserData;
import com.adz.adzimpression.repository.ManageUsersRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ManageUserServiceImpl implements ManageUserService{


    private final ModelMapper mapper;
    private final ManageUsersRepository manageUsersRepository;
    private  final AuditLogServiceImpl auditLogService;

    @Override
    @Cacheable(value = "manageUser",key = "'ALL'")
    public ApiResponseManageUser getAllManageUser() {

        List<InformationManagerUser> informationManagerUsers=manageUsersRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationManagerUsers,"Users fetched successfully");
    }

    @Override
    @CacheEvict(value = "manageUser",allEntries = true)
    @Transactional
    public ApiResponseManageUser createManageUser(ApiRequestManageUser apiRequestManageUser, HttpServletRequest header) {

        ManageUsers manageUsers=mapper.map(apiRequestManageUser,ManageUsers.class);
        boolean duplicateEmail=manageUsersRepository.existsByEmail(manageUsers.getEmail());
        if(duplicateEmail)
        {
            throw new ResourceAlreadyExistsException(409,"Email Already Exists");
        }
         ManageUsers savedManageUser=manageUsersRepository.save(manageUsers);
        auditLogService.auditlogsave("ManageUser",savedManageUser.getManageUsersId(), Long.valueOf(header.getHeader("UserId")),"Created",apiRequestManageUser);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedManageUser)),"Manage user created successfully");
    }

    @Override
    @Cacheable(value = "manageUser",key = "#manageUsersId")
    public ApiResponseManageUser getManageUserById(Long manageUsersId) {

        ManageUsers manageUsers=findByIdOrThrow(manageUsersId);
        return buildResponse(200,Collections.singletonList(mapToInfo(manageUsers)), "Manage user fetched successfully");
    }

    @Override
    @CacheEvict(value = "manageUser",allEntries = true)
    @Transactional
    public ApiResponseManageUser updateManageUserById(Long manageUsersId, ApiRequestManageUser apiRequestManageUser,HttpServletRequest header) {

        ManageUsers manageUsers=findByIdOrThrow(manageUsersId);
        boolean duplicateEmail=manageUsersRepository.existsByEmail(apiRequestManageUser.getEmail());
        if(duplicateEmail)
        {
            throw new ResourceAlreadyExistsException(409,"Email Already Exists");
        }
        manageUsers.setEmail(apiRequestManageUser.getEmail());
        manageUsers.setFirstName(apiRequestManageUser.getFirstName());
        manageUsers.setLastName(apiRequestManageUser.getLastName());
        manageUsers.setUserAccess(apiRequestManageUser.getUserAccess());
        manageUsers.setAdministrative(apiRequestManageUser.isAdministrative());
        manageUsers.setAddFunds(apiRequestManageUser.isAddFunds());
        manageUsers.setAssignAddFunds(apiRequestManageUser.isAssignAddFunds());
        ManageUsers updatedManageUser=manageUsersRepository.save(manageUsers);
        auditLogService.auditlogsave("ManageUser",manageUsersId, Long.valueOf(header.getHeader("UserId")),"Updated",apiRequestManageUser);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedManageUser)),"Manage user updated successfully");
    }

    @Override
    @CacheEvict(value = "manageUser",allEntries = true)
    @Transactional
    public ApiResponseManageUser deleteManageUserById(Long manageUsersId,HttpServletRequest header) {

        ManageUsers manageUsers=findByIdOrThrow(manageUsersId);
        manageUsersRepository.delete(manageUsers);
        auditLogService.auditlogsave("ManageUser",manageUsersId, Long.valueOf(header.getHeader("UserId")),"Deleted",manageUsersId);
        return buildResponse(200,Collections.singletonList(mapToInfo(manageUsers)), "Manage user deleted successfully");
    }

    @Override
    @Cacheable(
            value = "manageUser",
            key = "T(String).valueOf(#range) + '::' + " +
                    "T(String).valueOf(#startDate) + '::' + " +
                    "T(String).valueOf(#endDate)"
    )
    public ApiResponseManageUser getBYDateRange(String range,Date startDate, Date endDate) {


        Date fromDate;
        Date toDate;

        ZoneId zoneId = ZoneId.systemDefault();

        if (range != null && !range.isEmpty()) {

            LocalDate today = LocalDate.now();

            switch (range.toUpperCase()) {

                case "TODAY":
                    fromDate = Date.from(
                            today.atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            today.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                case "YESTERDAY":
                    LocalDate yesterday = today.minusDays(1);
                    fromDate = Date.from(
                            yesterday.atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            yesterday.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                case "LAST_2_DAYS":
                    fromDate = Date.from(
                            today.minusDays(2).atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            today.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                case "LAST_7_DAYS":
                    fromDate = Date.from(
                            today.minusDays(7).atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            today.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                case "LAST_30_DAYS":
                    fromDate = Date.from(
                            today.minusDays(30).atStartOfDay(zoneId).toInstant()
                    );
                    toDate = Date.from(
                            today.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
                    );
                    break;

                default:
                    throw new RuntimeException("Invalid range value");
            }

        }
        else {

            if (startDate == null || endDate == null) {
                throw new RuntimeException("startDate and endDate are required");
            }

            LocalDate startLocalDate = startDate.toInstant()
                    .atZone(zoneId)
                    .toLocalDate();

            LocalDate endLocalDate = endDate.toInstant()
                    .atZone(zoneId)
                    .toLocalDate()
                    .minusDays(1);

            fromDate = Date.from(
                    startLocalDate.atStartOfDay(zoneId).toInstant()
            );

            toDate = Date.from(
                    endLocalDate.atTime(LocalTime.MAX).atZone(zoneId).toInstant()
            );
        }

        List<InformationManagerUser> informationManagerUsers=manageUsersRepository.findByCreatedAtBetween(fromDate,toDate)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationManagerUsers,"Data fetched successfully");
    }

    @Override
    @CacheEvict(value = "manageUser",allEntries = true)
    @Transactional
    public ApiResponseManageUser updateStatus(Long manageUsersId, Integer status,HttpServletRequest header) {

        ManageUsers manageUsers=findByIdOrThrow(manageUsersId);
        manageUsers.setStatus(status);
        ManageUsers updatedStatus=manageUsersRepository.save(manageUsers);
        auditLogService.auditlogsave("ManageUser",manageUsersId, Long.valueOf(header.getHeader("UserId")),"Status Updated",status);

        return buildResponse(200,Collections.singletonList(mapToInfo(updatedStatus)),"Status updated successfully");
    }

    private ApiResponseManageUser buildResponse(int status, List<InformationManagerUser> data, String message)
    {
        return new ApiResponseManageUser(status,new ManageUserData(data==null? Collections.emptyList() :data),message);
    }

    private InformationManagerUser mapToInfo(ManageUsers manageUsers)
    {
        return mapper.map(manageUsers, InformationManagerUser.class);
    }

    private ManageUsers findByIdOrThrow(Long manageUsersId) {
        return manageUsersRepository.findById(manageUsersId)
                .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.MANAGE_USER, "Manage user not found "));
    }
}
