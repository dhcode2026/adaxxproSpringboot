package com.adz.adzimpression.repository;

import com.adz.adzimpression.model.Role;
import com.adz.adzimpression.payload.role.AccessRoleRecordDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    @Query(value = """
        SELECT a.menu_id, b.sub_menu_id
        FROM menu a
        LEFT JOIN sub_menu b 
        ON b.menu_id = a.menu_id
        """, nativeQuery = true)
    List<Object[]> getMenuSubMenuMapping();


    @Query(value = """
     SELECT
         A.menu_id AS menuId,
         B.menu_name AS menuName,
         A.sub_menu_id AS subMenuId,
         C.sub_menu_name AS subMenuName,
         A. can_view AS canView ,
         A.can_create AS canCreate,
         A.can_update AS canUpdate,
         A.can_report AS canReport,
         A.can_delete AS canDelete,
         A.role_id AS roleId,
         D.user_id AS userId,
         A.can_edit As canEdit,
         A.approve As canApprove
     FROM assign_role A
     LEFT JOIN menu B
         ON B.menu_id = A.menu_id
     LEFT JOIN admin D
         ON D.role_id = A.role_id
     LEFT JOIN sub_menu C
         ON C.sub_menu_id = A.sub_menu_id
     WHERE A.role_id = :roleId
""",nativeQuery = true)
    List<AccessRoleRecordDTO> findAllAccessRole(Integer roleId);


    @Query(value = """
     SELECT role_name FROM admin AS A
     LEFT JOIN role AS B ON B.role_id=A.role_id
     where A.user_id=:userId
     """,nativeQuery = true)
    String getRoleName(Long userId);

    @Query("SELECT a.tenantType FROM Role a WHERE a.roleId = :roleId")
    String findTenentTypeByroleId(@Param("roleId") Long roleId);

    @Query(value = """
        SELECT role_id
        FROM role
        WHERE role_id = 8
        """, nativeQuery = true)
    List<Long> findAccountmanager();

}