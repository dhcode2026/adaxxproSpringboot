package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.authentication.LoginRequest;
import com.adz.adzimpression.payload.authentication.LoginResponse;
import com.adz.adzimpression.payload.user.AdvertiserListResponse;
import com.adz.adzimpression.payload.user.ApiRequestUser;
import com.adz.adzimpression.payload.user.ApiResponseUser;
import com.adz.adzimpression.payload.user.InformationUser;
import com.adz.adzimpression.repository.AdminRepository;
import com.adz.adzimpression.security.jwt.JwtUtils;
import com.adz.adzimpression.security.service.CustomUserDetails;
import com.adz.adzimpression.service.user.UserService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class UserController {


    private  UserService userService;
    private  JwtUtils jwtUtils;
    private  AuthenticationManager authenticationManager;
    private AdminRepository adminRepository;


    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody LoginRequest loginRequest){

        List<AdvertiserListResponse> advertisers = List.of();
       AdvertiserListResponse accountmanagers = null;

        Authentication authentication;

        try {
            authentication=authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()
                    )
            );

        }
        catch (Exception exception){

            Map<String,Object> map=new HashMap<>();

            map.put("Message",exception.getMessage());
            map.put("Status",false);
            return new ResponseEntity<>(map, HttpStatus.BAD_REQUEST);
        }


        SecurityContextHolder.getContext().setAuthentication(authentication);
        CustomUserDetails customUserDetails=(CustomUserDetails) authentication.getPrincipal();
        String roleName = customUserDetails.getRole().getRoleName();
        if (customUserDetails.getRoleId() == 8L) {
           advertisers = adminRepository.findAdvertiserByAccountManagerId(customUserDetails.getUserId());
        }

        if(customUserDetails.getRoleId() == 3L) {
            accountmanagers = adminRepository.findAccountManagerByAdvertiserId(customUserDetails.getUserId());
        }

        String token= jwtUtils.generateTokenFromUserName(customUserDetails);
        Long userId=customUserDetails.getUserId();
        List<String> role=customUserDetails.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList());
        LoginResponse response=new LoginResponse(customUserDetails.getUsername(),customUserDetails.getEmail(),userId,token, role,customUserDetails.getRoleId(),customUserDetails.getAgencyId(),customUserDetails.getAdvertiserId(),  advertisers,accountmanagers);
        return ResponseEntity.ok(response);

    }


    @GetMapping("/getAllUser")
    public ResponseEntity<Page<InformationUser>> getAllUser(
            @RequestParam int page,
            @RequestParam int size) {

        return ResponseEntity.ok(userService.getAllUser(page, size));
    }


    @PostMapping("/createUser")
    public ResponseEntity<ApiResponseUser> createUser(@RequestBody ApiRequestUser apiRequestUser, HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(apiRequestUser,header));
    }

    @GetMapping("/getUserById/{userId}")
    public ResponseEntity<ApiResponseUser> getUserById(@PathVariable Long userId)
    {
        return  ResponseEntity.ok(userService.getUserById(userId));
    }


    @PutMapping("/updateUserById/{userId}")
    public ResponseEntity<ApiResponseUser> updateUserById(@PathVariable Long userId, @RequestBody ApiRequestUser apiRequestUser, HttpServletRequest header)
    {
        return  ResponseEntity.ok(userService.updateUserById(userId,apiRequestUser,header));
    }

    @DeleteMapping("/deleteUserById/{userId}")
    public ResponseEntity<ApiResponseUser> deleteUserById(@PathVariable Long userId,HttpServletRequest header)
    {
        return   ResponseEntity.ok(userService.deleteUserById(userId,header));
    }


    @GetMapping("/getBYDateRange")
    public ResponseEntity<ApiResponseUser> getBYDateRange(
            @RequestParam(name = "startDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
            @RequestParam(name = "endDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate
    )
    {
        return ResponseEntity.ok(userService.getBYDateRange(startDate, endDate));
    }


    @PutMapping("/updateStatus/{userId}")
    public ResponseEntity<ApiResponseUser> updateStatus(@PathVariable Long userId, @RequestParam Integer status,HttpServletRequest header)
    {
        return  ResponseEntity.ok(userService.updateStatus(userId,status,header));
    }

    @GetMapping("/getAllAdvertiser")
    public List<String> getAllAdvertiser() {
        return userService.getAllAdvertiser();
    }
}
