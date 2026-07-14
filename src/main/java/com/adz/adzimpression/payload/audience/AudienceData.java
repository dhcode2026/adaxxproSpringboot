package com.adz.adzimpression.payload.audience;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AudienceData implements Serializable {

    private List<InformationAudience> informationAudiences;
}
