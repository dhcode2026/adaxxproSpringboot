package com.adz.adzimpression.payload.simplebid;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationSimpleBid implements Serializable {

    private Long simpleBidId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
}
