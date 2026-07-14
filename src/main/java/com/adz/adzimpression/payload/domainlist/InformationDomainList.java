package com.adz.adzimpression.payload.domainlist;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationDomainList implements Serializable {


    private Long domainListId;
    private String name;
    private String listType;
    private List<String> domains;
    private Integer domainListCount;
    private byte[] fileData;
    private Date createdAt;
    private Date updatedAt;
}
