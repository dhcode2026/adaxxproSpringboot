package com.adz.adzimpression.payload.role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationRole implements Serializable {

    private Long roleId;
    private String roleName;
    private String tenantType;
    private Integer status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
