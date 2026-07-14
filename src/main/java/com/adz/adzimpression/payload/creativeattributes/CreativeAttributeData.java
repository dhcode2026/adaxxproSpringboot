package com.adz.adzimpression.payload.creativeattributes;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreativeAttributeData  implements Serializable {
    private List<InformationCreativeAttribute> informationCreativeAttributes;
    
}
