package com.adz.adzimpression.service.addons;

import com.adz.adzimpression.payload.addons.ApiRequestAddons;
import com.adz.adzimpression.payload.addons.ApiResponseAddons;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Date;

public interface AddonsService {

    ApiResponseAddons createAddons(ApiRequestAddons apiRequestAddons, HttpServletRequest header);

    ApiResponseAddons getAllAddons();

    ApiResponseAddons getAddonsById(Long addonsId);

    ApiResponseAddons deleteAddonsById(Long addonsId,HttpServletRequest header);

    ApiResponseAddons updateAddonsById(Long addonsId,ApiRequestAddons apiRequestAddons,HttpServletRequest header);

    ApiResponseAddons getBYDateRange(Date startDate, Date endDate);
}
