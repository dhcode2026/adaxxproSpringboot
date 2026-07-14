package com.adz.adzimpression.payload.universal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationUniversal implements Serializable {

    private Long universalId;
    private String universalName;
    private Date createdAt;
    private Date updatedAt;
    private Integer status;


}
