package com.adz.adzimpression.service.bannersize;

import com.adz.adzimpression.model.BannerSize;
import com.adz.adzimpression.payload.bannersize.ApiRequestBannerSize;
import com.adz.adzimpression.payload.bannersize.ApiResponseBannerSize;
import com.adz.adzimpression.payload.bannersize.BannerSizeData;
import com.adz.adzimpression.payload.bannersize.InformationBannerSize;
import com.adz.adzimpression.repository.BannerSizeRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BannerSizeServiceImpl implements BannerSizeService{

    private final BannerSizeRepository bannerSizeRepository;
    private final ModelMapper modelMapper;
    private final AuditLogServiceImpl auditLogService;



    private ApiResponseBannerSize buildResponse(int status, List<InformationBannerSize> data,String message)
    {
        return new ApiResponseBannerSize(status,new BannerSizeData(data==null? Collections.emptyList():data),message);
    }

    private InformationBannerSize mapToInfo(BannerSize bannerSize)
    {
        return modelMapper.map(bannerSize, InformationBannerSize.class);
    }

    @Override
    public ApiResponseBannerSize getAllBannerSize() {

        List<InformationBannerSize> informationBannerSizes=bannerSizeRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationBannerSizes,"bannerSize data fetched successfully");
    }

    @Override
    public ApiResponseBannerSize createBannerSize(ApiRequestBannerSize apiRequestBannerSize,HttpServletRequest header) {

        BannerSize bannerSize=modelMapper.map(apiRequestBannerSize,BannerSize.class);
        BannerSize savedBannerSize=bannerSizeRepository.save(bannerSize);

        Long userId = parseUserIdFromHeader(header);
        auditLogService.auditlogsave("BannerSize",savedBannerSize.getId(), userId,"Created",apiRequestBannerSize);

        return buildResponse(201,Collections.singletonList(mapToInfo(savedBannerSize)),"bannerSize created successfully");
    }

    private Long parseUserIdFromHeader(HttpServletRequest header) {
        if (header == null) {
            return null;
        }

        String userIdHeader = header.getHeader("userId");
        if (userIdHeader == null || userIdHeader.isBlank()) {
            userIdHeader = header.getHeader("user_id");
        }

        if (userIdHeader == null || userIdHeader.isBlank()) {
            return null;
        }

        try {
            return Long.valueOf(userIdHeader.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
