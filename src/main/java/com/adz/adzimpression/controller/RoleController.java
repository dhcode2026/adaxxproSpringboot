package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.assignrole.ApiRequestAssignRole;
import com.adz.adzimpression.payload.role.AccessRoleRecordDTO;
import com.adz.adzimpression.payload.role.ApiRequestRole;
import com.adz.adzimpression.payload.role.ApiResponseRole;
import com.adz.adzimpression.service.role.RoleService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/role")
@RequiredArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @GetMapping("/getAllRole")
    public ResponseEntity<ApiResponseRole> getAllRole()
    {
        return ResponseEntity.ok(roleService.getAllRole());
    }

    @PostMapping("/createRole")
    public ResponseEntity<ApiResponseRole> createRole(@RequestBody ApiRequestRole apiRequestRole, HttpServletRequest httpServletRequest)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(roleService.createRole(apiRequestRole,httpServletRequest));
    }

    @GetMapping("/getRoleById/{roleId}")
    public ResponseEntity<ApiResponseRole> getRoleById(@PathVariable Long roleId)
    {
        return ResponseEntity.ok(roleService.getRoleById(roleId));
    }

    @PutMapping("/updateRoleById/{roleId}")
    public ResponseEntity<ApiResponseRole> updateRoleById(@PathVariable Long roleId, @RequestBody ApiRequestRole apiRequestRole, HttpServletRequest httpServletRequest)
    {
        return ResponseEntity.ok(roleService.updateRoleById(roleId,apiRequestRole,httpServletRequest));
    }

    @DeleteMapping("/deleteRoleById/{roleId}")
    public ResponseEntity<ApiResponseRole> deleteRoleById(@PathVariable Long roleId, HttpServletRequest httpServletRequest)
    {
        return ResponseEntity.ok(roleService.deleteRoleById(roleId,httpServletRequest));
    }

    @PostMapping("/getAccessRoleRecord")
    public ResponseEntity<List<AccessRoleRecordDTO>>  getAccessRoleRecord(@RequestBody ApiRequestAssignRole request)
    {
        return ResponseEntity.ok(roleService.getAccessRoleRecord(request));
    }

}