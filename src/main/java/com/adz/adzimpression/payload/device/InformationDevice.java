package com.adz.adzimpression.payload.device;

import com.adz.adzimpression.model.Version;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationDevice implements Serializable {


    private Long deviceId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
    private List<Version> versions;
}
