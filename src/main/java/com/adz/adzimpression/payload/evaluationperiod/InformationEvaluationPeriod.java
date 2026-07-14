package com.adz.adzimpression.payload.evaluationperiod;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationEvaluationPeriod implements Serializable {

    private Long  evaluationPeriodId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
}
