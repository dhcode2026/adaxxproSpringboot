package com.adz.adzimpression.service.user;

import com.adz.adzimpression.payload.user.ApiRequestUser;
import com.adz.adzimpression.payload.user.ApiResponseUser;
import com.adz.adzimpression.payload.user.InformationUser;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;

import java.util.Date;
import java.util.List;

public interface UserService {
    Page<InformationUser> getAllUser(int page, int size);

    ApiResponseUser createUser(ApiRequestUser apiRequestUser, HttpServletRequest header);

    ApiResponseUser getUserById(Long userId);

    ApiResponseUser updateUserById(Long userId, ApiRequestUser apiRequestUser, HttpServletRequest header);

    ApiResponseUser deleteUserById(Long userId, HttpServletRequest header);

    ApiResponseUser getBYDateRange(Date startDate, Date endDate);

    ApiResponseUser updateStatus(Long userId, Integer status, HttpServletRequest header);

    List<String> getAllAdvertiser();
}
