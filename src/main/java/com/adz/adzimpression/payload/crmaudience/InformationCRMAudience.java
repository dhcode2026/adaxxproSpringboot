package com.adz.adzimpression.payload.crmaudience;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationCRMAudience implements Serializable {

    private Long CRMAudienceId;
    private String name;
    private String notes;
    private Date createdAt;
    private Date updatedAt;
    private Integer status;
}
