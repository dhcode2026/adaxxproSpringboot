package com.adz.adzimpression.payload.exchange;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationExchange implements Serializable {

    private Long exchangeId;
    private Long exchangeUniqueId;
    private String name;
    private String exchangeEKey;
    private String exchangeIKey;
    private Integer supplyChain;
    private Integer multiBidder;
    private String openRtbVersion;
    private String exchangeUrl;
    private Date createdAt;
    private Date updatedAt;
}
