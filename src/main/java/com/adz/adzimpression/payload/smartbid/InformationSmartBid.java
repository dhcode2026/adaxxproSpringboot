package com.adz.adzimpression.payload.smartbid;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationSmartBid implements Serializable {

    private Long smartBidId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
}
