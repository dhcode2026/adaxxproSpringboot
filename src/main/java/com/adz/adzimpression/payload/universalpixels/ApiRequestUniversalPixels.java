package com.adz.adzimpression.payload.universalpixels;

import com.adz.adzimpression.payload.newruleset.ApiRequestNewRuleSet;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestUniversalPixels {

    private String name;
    private Set<ApiRequestNewRuleSet> newRuleSet;
}
