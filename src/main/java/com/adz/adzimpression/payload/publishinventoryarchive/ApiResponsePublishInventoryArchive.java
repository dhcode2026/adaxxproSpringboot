package com.adz.adzimpression.payload.publishinventoryarchive;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponsePublishInventoryArchive implements Serializable {

    @JsonProperty("status")
    private Integer status;
    @JsonProperty("data")
    private PublishInventoryArchiveData publishInventoryArchiveData;
    @JsonProperty("message")
    private String message;
}
