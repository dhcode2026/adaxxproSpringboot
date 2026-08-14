package com.adz.adzimpression.service.domainlist;

import com.adz.adzimpression.payload.domainlist.ApiRequestDomainList;
import com.adz.adzimpression.payload.domainlist.ApiResponseDomainList;
import com.adz.adzimpression.payload.domainlist.InformationDomainList;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

public interface DomainListService {
    Page<InformationDomainList> getAllDomainList(int page, int size);

    ApiResponseDomainList createDomainList(ApiRequestDomainList apiRequestDomainList, HttpServletRequest header);

    ApiResponseDomainList getDomainListById(Long domainListId);

    ApiResponseDomainList updateDomainListById(Long domainListId, ApiRequestDomainList apiRequestDomainList, HttpServletRequest header);

    ApiResponseDomainList deleteDomainListById(Long domainListId, HttpServletRequest header);

    ApiResponseDomainList uploadFile(Long domainListId, MultipartFile file, HttpServletRequest header);

    byte[]  downloadFile(Long domainListId);
}
