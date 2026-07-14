package com.adz.adzimpression.payload.browser;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationBrowser implements Serializable {

    private Long browserId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
}
