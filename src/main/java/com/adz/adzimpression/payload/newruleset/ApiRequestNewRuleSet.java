package com.adz.adzimpression.payload.newruleset;

import com.adz.adzimpression.model.AddRule;
import com.adz.adzimpression.payload.addrule.ApiRequestAddRule;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestNewRuleSet implements Serializable {

    private List<String> AddToAudiences;
    private  List<String> RemoveFromAudiences;
    private List<String> AddToConversions;
    private Set<ApiRequestAddRule> addRules;
}
