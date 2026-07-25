package com.adz.adzimpression.service.advertiser;


import com.adz.adzimpression.payload.advertiser.AdvertiserDTO;
import com.adz.adzimpression.payload.user.AccountManagerResponse;
import com.adz.adzimpression.repository.AdminRepository;
import com.adz.adzimpression.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


@Service
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {

    private static final Logger log = LoggerFactory.getLogger(AdminServiceImpl.class);

    private final AdminRepository adminRepository;
    private final RoleRepository roleRepository;

    @Override
    public ResponseEntity<?> getAdvertiserList(String userIdHeader) {

        if (userIdHeader == null || userIdHeader.isEmpty()) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "status", false,
                            "message", "user_id header is missing"
                    ));
        }

        Long userId;

        try {

            userId = Long.parseLong(userIdHeader);

        } catch (NumberFormatException e) {

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "status", false,
                            "message", "Invalid user_id format"
                    ));
        }


        Long roleId = adminRepository.findRoleIdByUserId(userId);
        System.out.println("role Id ----->"+roleId);

        if(roleId != 1L && roleId != 2L && roleId !=3L && roleId!=8L){
          String  tenent = roleRepository.findTenentTypeByroleId(roleId);


            List<Object[]> results_newuser = List.of();

            switch (tenent){

                case "SuperAdmin":

                    results_newuser = adminRepository.findAllAdvertisers();
                    break;

                case "Agency":
                    roleId = 2L;
                    Long tennerUserId=adminRepository.finduserIdByRoleId(roleId);
                    results_newuser = adminRepository.findAdvertisersByAgency(tennerUserId);
                    break;

                case "Advertiser":
                    roleId = 3L;
                    tennerUserId=adminRepository.finduserIdByRoleId(roleId);
                    results_newuser = adminRepository.findAdvertisersByAgency(tennerUserId);
                    break;



            }
            List<AdvertiserDTO> advertiserList =
                    results_newuser.stream().map(row -> {

                        AdvertiserDTO dto = new AdvertiserDTO();

                        dto.setUserId(
                                row[0] != null ?
                                        ((Number) row[0]).longValue() : null
                        );

                        dto.setFirstName((String) row[1]);

                        dto.setLastName((String) row[2]);

                        dto.setEmail((String) row[3]);

                        dto.setStatus(
                                row[4] != null ?
                                        ((Number) row[4]).intValue() : null
                        );

                        dto.setRoleId(
                                row[5] != null ?
                                        ((Number) row[5]).longValue() : null
                        );

                        dto.setAdvertiserId(
                                row[6] != null ?
                                        ((Number) row[6]).longValue() : null
                        );

                        dto.setAgencyId(
                                row[7] != null ?
                                        ((Number) row[7]).longValue() : null
                        );

                        dto.setRoleName((String) row[8]);


                        return dto;

                    }).toList();


            return ResponseEntity.ok(
                    Map.of(
                            "status", true,
                            "message", "Advertiser list fetched successfully",
                            "data", advertiserList
                    )
            );

        }

        if(roleId == 8L){

            List<Object[]> results_newuser = adminRepository.findAdvertisersByAccountmanager(userId);

            List<AdvertiserDTO> advertiserList =
                    results_newuser.stream().map(row -> {

                        AdvertiserDTO dto = new AdvertiserDTO();

                        dto.setUserId(
                                row[0] != null ?
                                        ((Number) row[0]).longValue() : null
                        );

                        dto.setFirstName((String) row[1]);

                        dto.setLastName((String) row[2]);

                        dto.setEmail((String) row[3]);

                        dto.setStatus(
                                row[4] != null ?
                                        ((Number) row[4]).intValue() : null
                        );

                        dto.setRoleId(
                                row[5] != null ?
                                        ((Number) row[5]).longValue() : null
                        );

                        dto.setAdvertiserId(
                                row[6] != null ?
                                        ((Number) row[6]).longValue() : null
                        );

                        dto.setAgencyId(
                                row[7] != null ?
                                        ((Number) row[7]).longValue() : null
                        );
                        dto.setRoleName((String) row[8]);




                        return dto;

                    }).toList();


            return ResponseEntity.ok(
                    Map.of(
                            "status", true,
                            "message", "Advertiser list fetched successfully",
                            "data", advertiserList
                    )
            );

        }


        if (roleId == null) {

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                            "status", false,
                            "message", "User not found"
                    ));
        }

        List<Object[]> results;

        if (roleId == 1L) {
            results = adminRepository.findAllAdvertisers();


        } else if (roleId == 2L) {
            results = adminRepository.findAdvertisersByAgency(userId);


        } else if (roleId == 3L) {
            results = adminRepository.findAdvertiserByUserId(userId);

        } else {

            Long advertiserId =
                    adminRepository.findAdvertiserIdByUserId(userId);

            if (advertiserId != null) {

                results =
                        adminRepository.findAdvertisersByAdvertiserId(advertiserId);


            } else {

                Long agencyId =
                        adminRepository.findAgencyIdByUserId(userId);


                if (agencyId != null) {

                    results =
                            adminRepository.findAdvertisersByAgency(agencyId);

                } else {

                    return ResponseEntity
                            .status(HttpStatus.FORBIDDEN)
                            .body(Map.of(
                                    "status", false,
                                    "message", "No mapping found for user"
                            ));
                }
            }
        }



        List<AdvertiserDTO> advertiserList =
                results.stream().map(row -> {

                    AdvertiserDTO dto = new AdvertiserDTO();

                    dto.setUserId(
                            row[0] != null ?
                                    ((Number) row[0]).longValue() : null
                    );

                    dto.setFirstName((String) row[1]);

                    dto.setLastName((String) row[2]);

                    dto.setEmail((String) row[3]);

                    dto.setStatus(
                            row[4] != null ?
                                    ((Number) row[4]).intValue() : null
                    );

                    dto.setRoleId(
                            row[5] != null ?
                                    ((Number) row[5]).longValue() : null
                    );

                    dto.setAdvertiserId(
                            row[6] != null ?
                                    ((Number) row[6]).longValue() : null
                    );

                    dto.setAgencyId(
                            row[7] != null ?
                                    ((Number) row[7]).longValue() : null
                    );

                    dto.setRoleName((String) row[8]);


                    return dto;

                }).toList();



        return ResponseEntity.ok(
                Map.of(
                        "status", true,
                        "message", "Advertiser list fetched successfully",
                        "data", advertiserList
                )
        );


    }
    @Override
    public ResponseEntity<?> getAccountManagerList(String userIdHeader) {

        List<Long> accountManager_RoleId = roleRepository.findAccountmanager();
        List<AccountManagerResponse> accountManagerList =
                adminRepository.findAccountManagerList(accountManager_RoleId);


        return ResponseEntity.ok(
                Map.of(
                        "status", true,
                        "message", "AccountManager list fetched successfully",
                        "data", accountManagerList
                )
        );
    }
}

