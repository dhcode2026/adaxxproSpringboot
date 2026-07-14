package com.adz.adzimpression.payload.groups;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GroupsData implements Serializable {

    private List<InformationGroups> informationGroups;
}
