package com.adz.adzimpression.payload.submenu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationSubMenu implements Serializable {

    private Long subMenuId;
    private String subMenuName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
