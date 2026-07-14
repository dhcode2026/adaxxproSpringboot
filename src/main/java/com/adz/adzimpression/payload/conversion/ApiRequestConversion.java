package com.adz.adzimpression.payload.conversion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestConversion {

    private String name;
    private String notes;
    private Double secondaryPrice;
    private Boolean globalSetting;
    private String securityToken;
    private String userList;
    private String labelValue;
    private String defaultValue;
    private String baseUrl;
    private List<String> selectedMacros;
    private List<String> selectMmp;
    private String impressionUrl;
    private String pid;
    private String secondaryConversion;
    private String secondaryOtherValue;
    private String mmType;
    private String otherValue;
    private Long agencyId;
    private Long advertiserId;
    private Long userId;

}
