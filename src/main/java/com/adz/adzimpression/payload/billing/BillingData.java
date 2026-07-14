package com.adz.adzimpression.payload.billing;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BillingData implements Serializable {
    private List<InformationBilling> informationBillings;
}
