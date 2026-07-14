package com.adz.adzimpression.payload.domainlist;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DomainListData implements Serializable {

    private List<InformationDomainList> informationDomainList;
}
