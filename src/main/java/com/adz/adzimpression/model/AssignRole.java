package com.adz.adzimpression.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AssignRole {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long assignRoleId;
    @Column(name = "can_view")
    private Integer view=0;
    @Column(name = "can_create")
    private Integer create=0;
    @Column(name = "can_update")
    private Integer update=0;
    @Column(name = "can_report")
    private Integer report=0;
    @Column(name = "can_delete")
    private Integer delete=0;
    private Integer menuId=0;
    private Integer subMenuId=0;
    private Integer roleId;
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;
    @Column(name = "can_edit")
    private Integer edit=0;
    @Column(name = "approve")
    private Integer approve=0;

}
