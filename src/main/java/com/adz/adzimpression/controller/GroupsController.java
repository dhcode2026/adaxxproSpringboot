package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.groups.ApiRequestGroups;
import com.adz.adzimpression.payload.groups.ApiResponseGroups;
import com.adz.adzimpression.service.groups.GroupsService;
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
@RequestMapping("/group")
@RequiredArgsConstructor
public class GroupsController {

    private final GroupsService groupsService;

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getAllGroups")
    public ResponseEntity<ApiResponseGroups> getAllGroup()
    {
       return ResponseEntity.status(HttpStatus.OK).body(groupsService.getAllGroup());
    }

    @PreAuthorize(
                    "(hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "((hasRole('ALL_BRAND')or@brandAccess.check(#brandId)) and hasAnyRole('READ_WRITE')))"
    )
    @PostMapping("/createGroup")
    public ResponseEntity<ApiResponseGroups> createGroups(@RequestParam Long brandId, @RequestBody ApiRequestGroups apiRequestGroups,HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(groupsService.createGroups(brandId,apiRequestGroups,header));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') or hasAnyRole('READ_WRITE'))"
    )
    @PutMapping("/updateGroupById/{groupId}")
    public ResponseEntity<ApiResponseGroups> updateGroupById(@PathVariable Long groupId,@RequestBody ApiRequestGroups apiRequestGroups,HttpServletRequest header)
    {
       return ResponseEntity.status(HttpStatus.OK).body(groupsService.updateGroupById(groupId,apiRequestGroups,header));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') or hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getGroupById/{groupId}")
    public ResponseEntity<ApiResponseGroups> getGroupById(@PathVariable Long groupId)
    {
        return  ResponseEntity.status(HttpStatus.OK).body(groupsService.getGroupById(groupId));
    }

    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @DeleteMapping("/deleteGroupById/{groupId}")
    public ResponseEntity<ApiResponseGroups> deleteGroupById(@PathVariable Long groupId,HttpServletRequest header)
    {
        return  ResponseEntity.status(HttpStatus.OK).body(groupsService.deleteGroupById(groupId,header));
    }



    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getBYDateRange")
    public ResponseEntity<ApiResponseGroups> getBYDateRange(
            @RequestParam Long brandId,
            @RequestParam(name = "range",required = false) String range,
            @RequestParam(name = "startDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam(name = "endDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate
    )
    {
       return ResponseEntity.status(HttpStatus.OK).body(groupsService.getBYDateRange(brandId,range,startDate,endDate));
    }


    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_WRITE'))"
    )
    @PutMapping("/updateStatus/{groupId}")
    public ResponseEntity<ApiResponseGroups> updateStatus(@PathVariable Long groupId, @RequestParam Integer status,HttpServletRequest header)
    {
        return  ResponseEntity.status(HttpStatus.OK).body(groupsService.updateStatus(groupId,status,header));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/searchGroup")
    public ResponseEntity<ApiResponseGroups> searchGroup(@RequestParam String name)
    {
       return  ResponseEntity.status(HttpStatus.OK).body(groupsService.searchGroup(name));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "((hasRole('ALL_BRAND')or@brandAccess.check(#brandId)) and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getGroupByBrandId")
    public ResponseEntity<ApiResponseGroups> getGroupByBrandId(@RequestParam Long brandId)
    {
       return ResponseEntity.status(HttpStatus.OK).body(groupsService.getGroupByBrandId(brandId));
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getStatusNotAchieved")
    public ResponseEntity<ApiResponseGroups> getStatusNotAchieved()
    {
        return ResponseEntity.ok(groupsService.getStatusNotAchieved());
    }

    @PreAuthorize(
            "hasAnyRole('SUPER_ADMIN','MASTER_ADMIN') or " +
                    "(hasRole('ALL_BRAND') and hasAnyRole('READ_ONLY','READ_WRITE'))"
    )
    @GetMapping("/getStatus")
    public ResponseEntity<ApiResponseGroups> getStatus(@RequestParam Integer status)
    {
        return ResponseEntity.ok(groupsService.getStatus(status));
    }



}
