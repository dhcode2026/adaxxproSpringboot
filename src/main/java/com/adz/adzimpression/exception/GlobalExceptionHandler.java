package com.adz.adzimpression.exception;

import com.adz.adzimpression.payload.Campaign.ApiResponseCampaign;
import com.adz.adzimpression.payload.Campaign.CampaignData;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.addons.ApiResponseAddons;
import com.adz.adzimpression.payload.addset.AddSetData;
import com.adz.adzimpression.payload.addset.ApiResponseAddSet;
import com.adz.adzimpression.payload.assignrole.ApiResponseAssignRole;
import com.adz.adzimpression.payload.assignrole.AssignRoleData;
import com.adz.adzimpression.payload.audience.ApiResponseAudience;
import com.adz.adzimpression.payload.audience.AudienceData;
import com.adz.adzimpression.payload.banneraudio.ApiResponseBannerAudio;
import com.adz.adzimpression.payload.banneraudio.BannerAudioData;
import com.adz.adzimpression.payload.bannerimage.ApiResponseBannerImage;
import com.adz.adzimpression.payload.bannerimage.BannerImageData;
import com.adz.adzimpression.payload.bannernative.ApiResponseBannerNative;
import com.adz.adzimpression.payload.bannernative.BannerNativeData;
import com.adz.adzimpression.payload.bannervideos.ApiResponseBannerVideos;
import com.adz.adzimpression.payload.bannervideos.BannerVideosData;
import com.adz.adzimpression.payload.billing.ApiResponseBilling;
import com.adz.adzimpression.payload.brand.ApiResponseBrand;
import com.adz.adzimpression.payload.brand.BrandData;
import com.adz.adzimpression.payload.browser.ApiResponseBrowser;
import com.adz.adzimpression.payload.browser.BrowserData;
import com.adz.adzimpression.payload.browserlanguage.ApiResponseBrowserLanguage;
import com.adz.adzimpression.payload.browserlanguage.BrowserLanguageData;
import com.adz.adzimpression.payload.category.ApiResponseCategory;
import com.adz.adzimpression.payload.category.CategoryData;
import com.adz.adzimpression.payload.categoryvalue.ApiResponseCategoryValue;
import com.adz.adzimpression.payload.categoryvalue.CategoryValueData;
import com.adz.adzimpression.payload.conversion.ApiResponseConversion;
import com.adz.adzimpression.payload.conversion.ConversionData;
import com.adz.adzimpression.payload.conversionevent.ApiResponseConversionEvent;
import com.adz.adzimpression.payload.conversionevent.ConversionEventData;
import com.adz.adzimpression.payload.country.ApiResponseCountry;
import com.adz.adzimpression.payload.country.CountryData;
import com.adz.adzimpression.payload.creatives.ApiResponseCreatives;
import com.adz.adzimpression.payload.creatives.CreativesData;
import com.adz.adzimpression.payload.crmaudience.ApiResponseCRMAudience;
import com.adz.adzimpression.payload.crmaudience.CRMAudienceData;
import com.adz.adzimpression.payload.deal.ApiResponseDeal;
import com.adz.adzimpression.payload.deal.DealData;
import com.adz.adzimpression.payload.device.ApiResponseDevice;
import com.adz.adzimpression.payload.device.DeviceData;
import com.adz.adzimpression.payload.domainlist.ApiResponseDomainList;
import com.adz.adzimpression.payload.domainlist.DomainListData;
import com.adz.adzimpression.payload.groups.ApiResponseGroups;
import com.adz.adzimpression.payload.groups.GroupsData;
import com.adz.adzimpression.payload.inventory.ApiResponseInventory;
import com.adz.adzimpression.payload.inventory.InventoryData;
import com.adz.adzimpression.payload.manageuser.ApiResponseManageUser;
import com.adz.adzimpression.payload.manageuser.ManageUserData;
import com.adz.adzimpression.payload.menu.ApiResponseMenu;
import com.adz.adzimpression.payload.menu.MenuData;
import com.adz.adzimpression.payload.primaryregion.ApiResponsePrimaryRegion;
import com.adz.adzimpression.payload.primaryregion.PrimaryRegionData;
import com.adz.adzimpression.payload.role.ApiResponseRole;
import com.adz.adzimpression.payload.role.RoleData;
import com.adz.adzimpression.payload.submenu.ApiResponseSubMenu;
import com.adz.adzimpression.payload.submenu.SubMenuData;
import com.adz.adzimpression.payload.universal.ApiResponseUniversal;
import com.adz.adzimpression.payload.universal.UniversalData;
import com.adz.adzimpression.payload.reporttype.ApiResponseReportType;
import com.adz.adzimpression.payload.reporttype.ReportTypeData;
import com.adz.adzimpression.payload.simplebid.ApiResponseSimpleBid;
import com.adz.adzimpression.payload.simplebid.SimpleBidData;
import com.adz.adzimpression.payload.smartbid.ApiResponseSmartBid;
import com.adz.adzimpression.payload.smartbid.SmartBidData;
import com.adz.adzimpression.payload.universalpixels.ApiResponseUniversalPixels;
import com.adz.adzimpression.payload.universalpixels.UniversalPixelsData;
import com.adz.adzimpression.payload.user.ApiResponseUser;
import com.adz.adzimpression.payload.user.UserData;
import com.adz.adzimpression.payload.version.ApiResponseVersion;
import com.adz.adzimpression.payload.version.VersionData;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> handleResourceNotFound(ResourceNotFoundException ex) {

        return switch (ex.getResourceType()) {

            case ADDON ->
                    buildResponse(new ApiResponseAddons(ex.getStatus(), new AddonsData(Collections.emptyList()), ex.getMessage()));

            case CRM_AUDIENCE ->
                    buildResponse(new ApiResponseCRMAudience(ex.getStatus(), new CRMAudienceData(Collections.emptyList()), ex.getMessage()));

            case BRAND ->
                    buildResponse(new ApiResponseBrand(ex.getStatus(), new BrandData(Collections.emptyList()), ex.getMessage()));

            case GROUP ->
                    buildResponse(new ApiResponseGroups(ex.getStatus(), new GroupsData(Collections.emptyList()), ex.getMessage()));

            case MANAGE_USER ->
                    buildResponse(new ApiResponseManageUser(ex.getStatus(), new ManageUserData(Collections.emptyList()), ex.getMessage()));

            case USER ->
                    buildResponse(new ApiResponseUser(ex.getStatus(), new UserData(Collections.emptyList()), ex.getMessage()));

            case CATEGORY ->
                    buildResponse(new ApiResponseCategory(ex.getStatus(), new CategoryData(Collections.emptyList()), ex.getMessage()));

            case DEVICE ->
                    buildResponse(new ApiResponseDevice(ex.getStatus(), new DeviceData(Collections.emptyList()), ex.getMessage()));

            case CONVERSION ->
                    buildResponse(new ApiResponseConversion(ex.getStatus(), new ConversionData(Collections.emptyList()), ex.getMessage()));

            case DOMAIN_LIST ->
                    buildResponse(new ApiResponseDomainList(ex.getStatus(), new DomainListData(Collections.emptyList()), ex.getMessage()));

            case INVENTORY ->
                    buildResponse(new ApiResponseInventory(ex.getStatus(), new InventoryData(Collections.emptyList()), ex.getMessage()));

            case AUDIENCE ->
                    buildResponse(new ApiResponseAudience(ex.getStatus(), new AudienceData(Collections.emptyList()), ex.getMessage()));

            case COUNTRY ->
                    buildResponse(new ApiResponseCountry(ex.getStatus(), new CountryData(Collections.emptyList()), ex.getMessage()));

            case PRIMARY_REGION ->
                    buildResponse(new ApiResponsePrimaryRegion(ex.getStatus(), new PrimaryRegionData(Collections.emptyList()), ex.getMessage()));

            case UNIVERSAL ->
                    buildResponse(new ApiResponseUniversal(ex.getStatus(), new UniversalData(Collections.emptyList()), ex.getMessage()));

            case SIMPLE_BID ->
                    buildResponse(new ApiResponseSimpleBid(ex.getStatus(), new SimpleBidData(Collections.emptyList()), ex.getMessage()));

            case SMART_BID ->
                    buildResponse(new ApiResponseSmartBid(ex.getStatus(), new SmartBidData(Collections.emptyList()), ex.getMessage()));

            case CATEGORY_VALUE ->
                    buildResponse(new ApiResponseCategoryValue(ex.getStatus(), new CategoryValueData(Collections.emptyList()), ex.getMessage()));

            case BROWSER ->
                    buildResponse(new ApiResponseBrowser(ex.getStatus(), new BrowserData(Collections.emptyList()), ex.getMessage()));

            case BROWSER_LANGUAGE ->
                    buildResponse(new ApiResponseBrowserLanguage(ex.getStatus(), new BrowserLanguageData(Collections.emptyList()), ex.getMessage()));

            case ADD_SET ->
                    buildResponse(new ApiResponseAddSet(ex.getStatus(), new AddSetData(Collections.emptyList()), ex.getMessage()));

            case VERSION ->
                    buildResponse(new ApiResponseVersion(ex.getStatus(), new VersionData(Collections.emptyList()), ex.getMessage()));

            case UNIVERSALPIXELS ->
                    buildResponse(new ApiResponseUniversalPixels(ex.getStatus(),new UniversalPixelsData(Collections.emptyList()), ex.getMessage()));

            case DEAL ->
                    buildResponse(new ApiResponseDeal(ex.getStatus(), new DealData(Collections.emptyList()), ex.getMessage()));

            case BANNERAUDIO ->
                    buildResponse(new ApiResponseBannerAudio(ex.getStatus(),new BannerAudioData(Collections.emptyList()), ex.getMessage()));

            case BANNERIMAGE ->
                    buildResponse(new ApiResponseBannerImage(ex.getStatus(),new BannerImageData(Collections.emptyList()), ex.getMessage()));

            case BANNERVIDEOS ->
                    buildResponse(new ApiResponseBannerVideos(ex.getStatus(),new BannerVideosData(Collections.emptyList()), ex.getMessage()));

            case BANNERNATIVE ->
                    buildResponse(new ApiResponseBannerNative(ex.getStatus(),new BannerNativeData(Collections.emptyList()),ex.getMessage()));

            case CAMPAIGN ->
                    buildResponse(new ApiResponseCampaign(ex.getStatus(), new CampaignData(Collections.emptyList()), ex.getMessage()));

            case CREATIVES ->
                    buildResponse(new ApiResponseCreatives(ex.getStatus(),new CreativesData(Collections.emptyList()), ex.getMessage()));


            case ROLE ->
                    buildResponse(new ApiResponseRole(ex.getStatus(), new RoleData(Collections.emptyList()), ex.getMessage()));
            case REPORT_TYPE ->
                    buildResponse(new ApiResponseReportType(ex.getStatus(), new ReportTypeData(Collections.emptyList()), ex.getMessage()));
            case CONVERSION_EVENT->
                    buildResponse(new ApiResponseConversionEvent(ex.getStatus(), new ConversionEventData(Collections.emptyList()), ex.getMessage()));

            case MENU ->
                    buildResponse(new ApiResponseMenu(ex.getStatus(), new MenuData(Collections.emptyList()), ex.getMessage()));

            case SUB_MENU ->
                    buildResponse(new ApiResponseSubMenu(ex.getStatus(), new SubMenuData(Collections.emptyList()), ex.getMessage()));
            case ASSIGN_ROLE ->
                    buildResponse(new ApiResponseAssignRole(ex.getStatus(), new AssignRoleData(Collections.emptyList()), ex.getMessage()));

            case BILLING_HISTORY ->
                    buildResponse(new ApiResponseBilling(ex.getStatus(), new com.adz.adzimpression.payload.billing.BillingData(Collections.emptyList()), ex.getMessage()));
        };
    }

    private ResponseEntity<?> buildResponse(Object body) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<Map<String, Object>> resourceAlreadyExistsException(ResourceAlreadyExistsException exception)
    {
        Map<String, Object> response = new HashMap<>();
        response.put("status", exception.getStatus());
        response.put("message", exception.getMessage());
        return new ResponseEntity<>(response,HttpStatus.CONFLICT);
    }

    @ExceptionHandler(CustomAccessDeniedException.class)
    public ResponseEntity<?> handleAccessDenied(AccessDeniedException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleException(Exception exception)
    {
        Map<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.INTERNAL_SERVER_ERROR);
        response.put("message", exception.getMessage());
        return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
