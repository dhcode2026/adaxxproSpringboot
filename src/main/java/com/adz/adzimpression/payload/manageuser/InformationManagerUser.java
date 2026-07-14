package com.adz.adzimpression.payload.manageuser;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationManagerUser implements Serializable {

    private Long manageUsersId;
    private String email;
    private String firstName;
    private String lastName;
    private String userAccess;
    private boolean administrative;
    private boolean addFunds;
    private boolean assignAddFunds;
    private Integer status;
    private Date createdAt;
    private Date updatedAt;
}
