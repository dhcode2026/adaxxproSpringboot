package com.adz.adzimpression.payload.manageuser;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ManageUserData implements Serializable {

    private List<InformationManagerUser> informationManagerUsers;
}
