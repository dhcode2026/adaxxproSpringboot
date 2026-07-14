package com.adz.adzimpression.payload.evaluationperiod;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EvaluationPeriodData implements Serializable {

    private List<InformationEvaluationPeriod> evaluationPeriods;
}
