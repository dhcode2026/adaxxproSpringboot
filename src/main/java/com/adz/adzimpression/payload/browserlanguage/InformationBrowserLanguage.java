package com.adz.adzimpression.payload.browserlanguage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationBrowserLanguage implements Serializable {

    private Long browserLanguageId;
    private String name;
    private Date createdAt;
    private Date updatedAt;
}
