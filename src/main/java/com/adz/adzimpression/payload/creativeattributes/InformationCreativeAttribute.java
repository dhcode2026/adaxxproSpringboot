package com.adz.adzimpression.payload.creativeattributes;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationCreativeAttribute implements Serializable {
    private Long creativeAttributeId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
}
