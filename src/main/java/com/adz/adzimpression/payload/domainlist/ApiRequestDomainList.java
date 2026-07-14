package com.adz.adzimpression.payload.domainlist;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestDomainList {

    private String name;
    private String listType;
    private List<String> domains;

}
