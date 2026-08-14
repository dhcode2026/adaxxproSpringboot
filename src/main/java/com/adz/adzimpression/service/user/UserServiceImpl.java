package com.adz.adzimpression.service.user;

import com.adz.adzimpression.exception.ResourceAlreadyExistsException;
import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.model.Role;
import com.adz.adzimpression.model.User;
import com.adz.adzimpression.model.UserProfile;
import com.adz.adzimpression.payload.user.*;
import com.adz.adzimpression.repository.RoleRepository;
import com.adz.adzimpression.repository.UserProfileRepository;
import com.adz.adzimpression.repository.UserRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService{


    private  ModelMapper mapper;
    private  PasswordEncoder passwordEncoder;
    private  UserRepository userRepository;
    private  RoleRepository roleRepository;
    private AuditLogServiceImpl auditLogService;
    private UserProfileRepository userProfileRepository;

    @Override
    public Page<InformationUser> getAllUser(int page , int size) {

        Pageable pageable = PageRequest.of(page, size);

        return userRepository.findAll(pageable).map(this::mapToInfo);

//        return buildResponse(200,informationUsers,"users fetched successfully");
    }

    @Override
    public ApiResponseUser createUser(ApiRequestUser request,HttpServletRequest header) {

        Role role=roleRepository.findById(request.getRoleId())
                .orElseThrow(()->new ResourceNotFoundException(404,ResourceType.ROLE,"role not found"));

        User user=mapper.map(request,User.class);
        UserProfile userProfile=mapper.map(request,UserProfile.class);

        boolean duplicateEmail=userRepository.existsByEmail(user.getEmail());

        if(duplicateEmail)
        {
            throw new ResourceAlreadyExistsException(409,"Email Already Exists");
        }

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        boolean isAdvertiser = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("Advertiser"));

        if(isAdvertiser)
        {
            if(request.getAgencyId()!=null && request.getAdvertiserId()!=null) {
                user.setAgencyId(request.getAgencyId());
                user.setAdvertiserId(request.getUserId());
            }
            else
            {
                throw new IllegalArgumentException("Agency id  and Advertiser id not found");
            }
        }

        boolean isAgency = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("Agency"));


        if(isAgency)
        {
            user.setAgencyId(request.getAgencyId());
        }



        Set<String> allowedRoles = Set.of(
                "SuperAdmin",
                "Agency",
                "Advertiser",
                "Accountmanager"
        );

        boolean hasRequiredRole = auth.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(allowedRoles::contains);

        if(!hasRequiredRole)
        {
            if (request.getAgencyId()!=null && request.getAdvertiserId()!=null) {

                user.setAgencyId(request.getAgencyId());
                user.setAdvertiserId(request.getAdvertiserId());
            }
            else
            {
                throw new IllegalArgumentException("Agency id or advertiser id not found");
            }
        }


        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setAccount_manager_id(request.getAccountManagerId());

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(role);
        user.setRoleId(role.getRoleId());
        User savedUser=userRepository.save(user);

        userProfile.setUser(savedUser);
        userProfile.setFirstName(request.getFirstName());
        userProfile.setLastName(request.getLastName());
        userProfile.setEmail(request.getEmail());
        userProfile.setPhoneNumber(request.getPhoneNumber());
        userProfile.setCompanyName(request.getCompanyName());
        userProfile.setProfileImage(request.getProfileImage());

        UserProfile savedprofile =userProfileRepository.save(userProfile);

        InformationUser info = mapToInfo(savedUser);

        info.setPhoneNumber(savedprofile.getPhoneNumber());
        info.setCompanyName(savedprofile.getCompanyName());
        info.setProfileImage(savedprofile.getProfileImage());


        auditLogService.auditlogsave("User",savedUser.getUserId(), Long.valueOf(header.getHeader("userId")),"Created",request);
        return buildResponse(201,Collections.singletonList(info),"User created successfully");
    }

    @Override
    public ApiResponseUser getUserById(Long userId)
    {
        User user=findByIdOrThrow(userId);
        return buildResponse(200,Collections.singletonList(mapToInfo(user)), "User fetched successfully");
    }

    @Override
    public ApiResponseUser updateUserById(Long userId, ApiRequestUser apiRequestUser,HttpServletRequest header) {

        User user = findByIdOrThrow(userId);

        if (apiRequestUser.getEmail() != null) {
            user.setEmail(apiRequestUser.getEmail());
        }
        if (apiRequestUser.getFirstName() != null) {
            user.setFirstName(apiRequestUser.getFirstName());
        }
        if (apiRequestUser.getLastName() != null) {
            user.setLastName(apiRequestUser.getLastName());
        }
        if (apiRequestUser.getRoleId() != null) {
            user.setRoleId(apiRequestUser.getRoleId());
        }
        if (apiRequestUser.getAgencyId() != null) {
            user.setAgencyId(apiRequestUser.getAgencyId());
        }
        if (apiRequestUser.getAdvertiserId() != null) {
            user.setAdvertiserId(apiRequestUser.getAdvertiserId());
        }
        // if (apiRequestUser.getPassword() != null && !apiRequestUser.getPassword().isBlank()) {
        //     user.setPassword(passwordEncoder.encode(apiRequestUser.getPassword()));
        // }


        User savedUser = userRepository.save(user);
        UserProfile profile = userProfileRepository.findByUser(savedUser);
        if (profile != null) {

            if (apiRequestUser.getFirstName() != null) {
                profile.setFirstName(apiRequestUser.getFirstName());
            }

            if (apiRequestUser.getLastName() != null) {
                profile.setLastName(apiRequestUser.getLastName());
            }

            if (apiRequestUser.getEmail() != null) {
                profile.setEmail(apiRequestUser.getEmail());
            }

            if (apiRequestUser.getPhoneNumber() != null) {
                profile.setPhoneNumber(apiRequestUser.getPhoneNumber());
            }

            if (apiRequestUser.getCompanyName() != null) {
                profile.setCompanyName(apiRequestUser.getCompanyName());
            }

            if (apiRequestUser.getProfileImage() != null) {
                profile.setProfileImage(apiRequestUser.getProfileImage());
            }

            userProfileRepository.save(profile);
        }
        return buildResponse(200, Collections.singletonList(mapToInfo(savedUser)), "User updated successfully");
    }

    @Override
    public ApiResponseUser deleteUserById(Long userId,HttpServletRequest header) {

        User user=findByIdOrThrow(userId);
        userRepository.delete(user);
        auditLogService.auditlogsave("User",userId, Long.valueOf(header.getHeader("userId")),"Deleted",userId);
        return buildResponse(200,Collections.singletonList(mapToInfo(user)), "User deleted successfully");

    }

    @Override
    public ApiResponseUser getBYDateRange(Date startDate, Date endDate) {

        List<InformationUser> informationUsers=userRepository.findByCreatedAtBetween(startDate,endDate)
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationUsers,"Data fetched successfully");
    }

    @Override
    public ApiResponseUser updateStatus(Long userId, Integer status, HttpServletRequest httpServletRequest) {

        User user=findByIdOrThrow(userId);
        //   user.setStatus(status);
        User updatedStatus=userRepository.save(user);
        return buildResponse(200,Collections.singletonList(mapToInfo(updatedStatus)),"status updated successfully");
    }

    @Override
    public List<String> getAllAdvertiser() {

        return userRepository.findAllAdvertiser();
    }

    private User findByIdOrThrow(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.USER, "User not found "));
    }

    private InformationUser mapToInfo(User user)
    {
        InformationUser info = mapper.map(user,InformationUser.class);

        if (user.getUserProfile() != null) {
            info.setPhoneNumber(user.getUserProfile().getPhoneNumber());
            info.setCompanyName(user.getUserProfile().getCompanyName());
            info.setProfileImage(user.getUserProfile().getProfileImage());
            info.setAccount_manager_id(String.valueOf(user.getAccount_manager_id()));

        }
        return info;
    }

    private ApiResponseUser buildResponse(int status, List<InformationUser> data, String message)
    {
        return new ApiResponseUser(status,new UserData(data==null? Collections.emptyList():data),message);
    }



}
