package com.adz.adzimpression.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "conversion_mmp")
public class Conversion implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long conversionId;
    private String name;
    private String notes;
    private Double secondaryPrice;
    private Boolean globalSetting;
    private String userList;
    private String securityToken;
    private String impressionUrl;
    private List<String> selectMmp;
    private Integer status=1;
    private String labelValue;
    private String defaultValue;
    private List<String> selectedMacros;
    private String baseUrl;
    private String pid;
    private String mmType;
    private String otherValue;
    private String secondaryConversion;
    private String secondaryOtherValue;

    @CreationTimestamp
    @Temporal(TemporalType.DATE)
    @Column(updatable = false)
    private Date createdAt;

    @UpdateTimestamp
    @Temporal(TemporalType.DATE)
    private Date updatedAt;

    private Long agencyId;
    private Long advertiserId;
    private Long userId;
}
