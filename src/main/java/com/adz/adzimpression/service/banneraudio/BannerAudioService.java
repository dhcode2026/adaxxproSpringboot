package com.adz.adzimpression.service.banneraudio;

import com.adz.adzimpression.payload.banneraudio.ApiRequestBannerAudio;
import com.adz.adzimpression.payload.banneraudio.ApiResponseBannerAudio;
import jakarta.servlet.http.HttpServletRequest;

public interface BannerAudioService {
    ApiResponseBannerAudio getAllBannerAudio();

    ApiResponseBannerAudio updateBannerAudio(Long id, ApiRequestBannerAudio apiRequestBannerAudio, HttpServletRequest header);

    ApiResponseBannerAudio getBannerAudioById(Long id);
}
