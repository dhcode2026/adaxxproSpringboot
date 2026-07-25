//package com.adz.adzimpression.controller;
//
//import com.adz.adzimpression.payload.dashboard.ApiRequestDashboard;
//import com.adz.adzimpression.payload.dashboard.DashboardResponse;
//import com.adz.adzimpression.service.dashboardoverview.DashboardService;
//import jakarta.servlet.http.HttpServletRequest;
//import lombok.RequiredArgsConstructor;
//import org.springframework.data.domain.Page;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@CrossOrigin(origins = "*")
//@RestController
//@RequestMapping("/dashboardoverview")
//@RequiredArgsConstructor
//public class  DashboardController {
//
//    private final DashboardService dashboardService;
//
//    @PostMapping
//    public ResponseEntity<Page<DashboardResponse>> dashboard(@RequestBody ApiRequestDashboard request, HttpServletRequest header_request, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
//
//      return ResponseEntity.ok(dashboardService.dashboard(request,header_request,page, size));
//
//    }
//}

package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.dashboard.ApiRequestDashboard;
import com.adz.adzimpression.payload.dashboard.DashboardResponse;
import com.adz.adzimpression.service.dashboardoverview.DashboardService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/dashboardoverview")
@RequiredArgsConstructor
public class  DashboardController {

    private final DashboardService dashboardService;

    @PostMapping
    public ResponseEntity<List<DashboardResponse>> dashboard(@RequestBody ApiRequestDashboard request, HttpServletRequest header_request) {

        return ResponseEntity.ok(dashboardService.dashboard(request,header_request));
    }
}