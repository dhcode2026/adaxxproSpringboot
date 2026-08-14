package com.adz.adzimpression.payload.creatives;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationCreatives implements Serializable {

    private Object creativesId;

    private Object customerId;
    private Object subId;
    private Object type;
    private Object campaignId;
    private Object intervalStart;
    private Object intervalEnd;
    private Object totalBudget;
    private Object bidEcpm;
    private Object cur;
    private Object totalCost;
    private Object htmltemplate;
    private Object bids;
    private Object clicks;
    private Object pixels;
    private Object wins;
    private Object dailyBudget;
    private Object hourlyBudget;
    private Object dailyCost;
    private Object createdAt;
    private Object updatedAt;
    private Object name;
    private Object hourlyCost;
    private Object deals;
    private Object audioDuration;
    private Object audioBitrate;
    private Object audioProtocol;
    private Object audioApi;
    private Object rules;
    private Object interstitial;
    private Object widthRange;
    private Object heightRange;
    private Object widthHeightList;
    private Object extSpec;
    private Object attr;
    private Object audio;
    private Object audioUrl;
    private Object impressionTrackingUrl;
    private Object brandName;
    private Object destinationUrl;
    private Object contenttype;
    private Object brandCategory;
    private Object audioUpload;
    private Object position;
    private Object status;
    private Object linkToCampaign;

    private Object width;
    private Object height;
    private Object targetId;
    private Object frequencySpec;
    private Object frequencyExpire;
    private Object frequencyCount;
    private Object image;
    private Object bannerSize;
    private Object imageUpload;

    private Object nativeAssets;
    private Object nativeLink;
    private Object nativeTrkUrls;
    private Object nativeJsTracker;
    private Object nativeContext;
    private Object nativeContextsubtyp;
    private Object nativePlcmttype;
    private Object nativePlcmtct;
    private Object imageUrl;
    private Object brandDomain;
    private Object body;
    private Object headLine;
    private Object brand;
    private Object ctaText;
    private Object sponsoredLabel;
    private Object mediaType;
    private Object video;
    private Object iconLogo;
    private Object iconType;
    private Object link;

    private Object vastVideoWidth;
    private Object vastVideoHeight;
    private Object vastVideoLinearity;
    private Object vastVideoDuration;
    private Object vastVideoType;
    private Object vastVideoProtocol;
    private Object vastVideoBitrate;
    private Object mimeType;
    private Object videoUrl;
    private Object videoUpload;
    private Object vastXml;

    private Object agencyId;
    private Object advertiserId;
    private Object userId;
    private Object creativeAttributes;
    private  String creativePath;


    private Object   eventTrackingUrl;
    private Object  companionImpressionTrackingURL;
    private Object  companionDestinationUrl;
    private Object companionImage;
}