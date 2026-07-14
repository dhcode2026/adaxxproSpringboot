package com.adz.adzimpression.payload.role;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;

@Data
@AllArgsConstructor
public class AccessRoleRecordDTO implements Serializable {

    private Integer menuId;
    private String menuName;
    private Integer subMenuId;
    private String subMenuName;
    private Integer canView;
    private Integer canCreate;
    private Integer canUpdate;
    private Integer canReport;
    private Integer canDelete;
    private Integer roleId;
    private Long userId;
    private Integer canEdit;
    private Integer canApprove;


}
