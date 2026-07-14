package com.adz.adzimpression.payload.billing;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestBilling {

    private String name;

    private double fundAdd;

    private double availableFund;

    private String comments;

    private  String Status;

    private Long userId;

}
