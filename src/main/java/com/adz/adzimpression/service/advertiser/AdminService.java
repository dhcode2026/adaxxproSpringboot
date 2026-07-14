package com.adz.adzimpression.service.advertiser;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;

public interface AdminService {
    ResponseEntity<?> getAdvertiserList(String request);

    ResponseEntity<?> getAccountManagerList(String request);
}