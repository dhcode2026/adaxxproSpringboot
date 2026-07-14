package com.adz.adzimpression.service.creativeattribute;
import com.adz.adzimpression.payload.creativeattributes.ApiRequestCreativeAttribute;
import com.adz.adzimpression.payload.creativeattributes.ApiResponseCreativeAttribute;
import jakarta.servlet.http.HttpServletRequest;
public interface CreativeAttributeService {
    ApiResponseCreativeAttribute getAllCreativeAttributes();

    ApiResponseCreativeAttribute createCreativeAttribute(ApiRequestCreativeAttribute apiRequestCreativeAttribute, HttpServletRequest header);
}
