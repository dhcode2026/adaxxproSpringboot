package com.adz.adzimpression.payload.conversion;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationConversion implements Serializable {

    private Long conversionId;
    private String name;
    private String notes;
    private Integer status;
    private String labelValue;
    private String defaultValue;
    private Double secondaryPrice;
    private Boolean globalSetting;
    private String securityToken;
    private String pid;
    private String impressionUrl;
    private String secondaryConversion;
    private String secondaryOtherValue;
    private String mmType;
    private Object selectedMacros;
    private String baseUrl;
    private String otherValue;
    private Object selectMmp;
    private Date createdAt;
    private Date updatedAt;
    private Long agencyId;
    private Long advertiserId;
    private Long userId;
    private String userList;
}
