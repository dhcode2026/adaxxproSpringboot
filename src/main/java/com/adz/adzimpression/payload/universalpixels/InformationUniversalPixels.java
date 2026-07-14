package com.adz.adzimpression.payload.universalpixels;

import com.adz.adzimpression.model.NewRuleSet;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationUniversalPixels implements Serializable {

    private Long universalPixelsId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
    private Integer status ;
    private Set<NewRuleSet> newRuleSets;
}
