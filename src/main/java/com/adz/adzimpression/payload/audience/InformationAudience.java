package com.adz.adzimpression.payload.audience;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationAudience implements Serializable {

    private Long audienceId;
    private String name;
    private String notes;
    private Integer status;
    private Date createdAt;
    private Date updatedAt;
}
