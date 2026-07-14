package com.adz.adzimpression.payload.crmaudience;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CRMAudienceData implements Serializable {

    private List<InformationCRMAudience> informationCRMAudiences;
}
