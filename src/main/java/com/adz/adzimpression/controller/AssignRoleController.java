package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.assignrole.ApiRequestAssignRole;
import com.adz.adzimpression.payload.assignrole.ApiResponseAssignRole;
import com.adz.adzimpression.service.assignrole.AssignRoleService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/assignRole")
@RequiredArgsConstructor
public class AssignRoleController {

    private final AssignRoleService assignRoleService;


    @GetMapping("/getAllAssignRole")
    public ResponseEntity<ApiResponseAssignRole> getAllAssignRole()
    {
        return ResponseEntity.ok(assignRoleService.getAllAssignRole());
    }


    @GetMapping("/getAssignRoleById/{assignRoleId}")
    public ResponseEntity<ApiResponseAssignRole> getAssignRoleById(@PathVariable Long assignRoleId)
    {
        return ResponseEntity.ok(assignRoleService.getAssignRoleById(assignRoleId));
    }

    @PutMapping("/updateAssignRole")
    public ResponseEntity<ApiResponseAssignRole> updateAssignRoleById(@RequestBody ApiRequestAssignRole request, HttpServletRequest header)
    {
        return ResponseEntity.ok(assignRoleService.updateAssignRoleById(request,header));
    }

    @DeleteMapping("/deleteAssignRoleById/{assignRoleId}")
    public ResponseEntity<ApiResponseAssignRole> deleteAssignRoleById(@PathVariable Long assignRoleId,HttpServletRequest header)
    {
        return ResponseEntity.ok(assignRoleService.deleteAssignRoleById(assignRoleId,header));
    }
}
