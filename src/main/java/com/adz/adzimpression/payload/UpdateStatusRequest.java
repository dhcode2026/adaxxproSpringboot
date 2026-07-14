package com.adz.adzimpression.payload;

import lombok.Data;

@Data
public class UpdateStatusRequest {


    private String status;
    private Long attributeId;
    private Long userId;
    private Float platformFee;
    private String comments;

}
