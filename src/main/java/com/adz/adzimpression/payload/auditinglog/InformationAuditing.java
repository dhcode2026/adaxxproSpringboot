package com.adz.adzimpression.payload.auditinglog;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationAuditing implements Serializable {

    private Long id;
    private String attribute;
    private Long attributeId;
    private LocalDate createdAt;
    private Long createdBy;
    private Object event;
    private String eventStatus;
    private String name;

}
