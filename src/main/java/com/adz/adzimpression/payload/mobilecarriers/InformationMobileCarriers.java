package com.adz.adzimpression.payload.mobilecarriers;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationMobileCarriers implements Serializable {

    private Long carrierId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
}
