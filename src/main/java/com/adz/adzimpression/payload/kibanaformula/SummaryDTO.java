package com.adz.adzimpression.payload.kibanaformula;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SummaryDTO {
    private List<SummaryDailyDTO> data;
}
