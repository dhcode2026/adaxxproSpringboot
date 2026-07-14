package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.manageuser.ApiRequestManageUser;
import com.adz.adzimpression.payload.manageuser.ApiResponseManageUser;
import com.adz.adzimpression.service.manageuser.ManageUserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/manageUser")
@RequiredArgsConstructor
public class ManageUserController {

    private final ManageUserService manageUserService;


    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @GetMapping("/getAllManageUser")
    private ResponseEntity<ApiResponseManageUser> getAllManageUser()
    {
        return ResponseEntity.ok(manageUserService.getAllManageUser());
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @PostMapping("/createManageUser")
    public ResponseEntity<ApiResponseManageUser> createManageUser(@RequestBody ApiRequestManageUser apiRequestManageUser,HttpServletRequest header)
    {
       return ResponseEntity.status(HttpStatus.CREATED).body(manageUserService.createManageUser(apiRequestManageUser ,header));
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @GetMapping("/getManageUserById/{manageUsersId}")
    public ResponseEntity<ApiResponseManageUser> getManageUserById(@PathVariable Long manageUsersId)
    {
      return  ResponseEntity.ok(manageUserService.getManageUserById(manageUsersId));
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @PutMapping("/updateManageUserById/{manageUsersId}")
    public ResponseEntity<ApiResponseManageUser> updateManageUserById(@PathVariable Long manageUsersId,@RequestBody ApiRequestManageUser apiRequestManageUser,HttpServletRequest header)
    {
      return ResponseEntity.ok(manageUserService.updateManageUserById(manageUsersId,apiRequestManageUser,header));
    }

    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @DeleteMapping("/deleteManageUserById/{manageUsersId}")
    public ResponseEntity<ApiResponseManageUser> deleteManageUserById(@PathVariable Long manageUsersId,HttpServletRequest header)
    {
       return  ResponseEntity.ok(manageUserService.deleteManageUserById(manageUsersId,header));
    }


    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @GetMapping("/getBYDateRange")
    public ResponseEntity<ApiResponseManageUser> getBYDateRange(
            @RequestParam(name = "range",required = false)String range,
            @RequestParam(name = "startDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam(name = "endDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate
    )
    {
       return  ResponseEntity.ok(manageUserService.getBYDateRange(range,startDate,endDate));
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @PutMapping("/updateStatus/{manageUsersId}")
    public ResponseEntity<ApiResponseManageUser> updateStatus(@PathVariable Long manageUsersId, @RequestParam Integer status,HttpServletRequest header)
    {
        return  ResponseEntity.ok(manageUserService.updateStatus(manageUsersId,status,header));
    }
}
