package com.adz.adzimpression.payload.assignrole;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AssignRoleData {

    private List<InformationAssignRole> informationAssignRoles;
}
