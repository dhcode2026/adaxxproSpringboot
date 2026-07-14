package com.adz.adzimpression.payload.assignrole;

import com.adz.adzimpression.model.AssignRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiRequestAssignRole {

    private Integer roleId;
    private List<AssignRole> data;
}
