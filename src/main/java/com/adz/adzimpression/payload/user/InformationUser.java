package com.adz.adzimpression.payload.user;

import com.adz.adzimpression.model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationUser implements Serializable {

    private Long userId;
    private String email;
    private String password;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long agencyId;
    private Long advertiserId;
    private Role role;
    private String firstName;
    private String lastName;

    private String phoneNumber;
    private String companyName;
    private String profileImage;
    private String account_manager_id;

}
