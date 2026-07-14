package com.adz.adzimpression.payload.role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoleData implements Serializable {

    private List<InformationRole> informationRoles;
}
