package com.adz.adzimpression.payload.impressionctr;

public interface ImpressionCtrData {
    String getExchange();
    String getCountry();
    Long getCampaign_id();
    Long getCreative_id();
    Long getTotal_win();
    Long getClicks();
    Double getTotal_ctr();
    String getCampaign_name();
    String getAds_name();
}
