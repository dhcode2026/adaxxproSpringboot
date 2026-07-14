package com.adz.adzimpression.service.addset;

import com.adz.adzimpression.payload.addset.ApiRequestAddSet;
import com.adz.adzimpression.payload.addset.ApiResponseAddSet;
import jakarta.servlet.http.HttpServletRequest;

public interface AddSetService {
    ApiResponseAddSet getAllAddSet();

    ApiResponseAddSet createAddSet(ApiRequestAddSet apiRequestAddSet,HttpServletRequest header);

    ApiResponseAddSet getAddSetById(Long addSetId);

    ApiResponseAddSet updateAddSetById(Long addSetId, ApiRequestAddSet apiRequestAddSet,HttpServletRequest header);

    ApiResponseAddSet deleteAddSetById(Long addSetId, HttpServletRequest header);
}
