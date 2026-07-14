package com.adz.adzimpression.payload.assignrole;

import com.adz.adzimpression.model.Menu;
import com.adz.adzimpression.model.Role;
import com.adz.adzimpression.model.SubMenu;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InformationAssignRole {


    private Long assignRoleId;
    private Integer view;
    private Integer create;
    private Integer update;
    private Integer report;
    private Integer delete;
    private Integer menuId;
    private Integer subMenuId;
    private Integer roleId;
    private  Integer edit;
    private Integer approve;


}
