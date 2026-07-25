//package com.adz.adzimpression.service.dashboardoverview;
//
//import com.adz.adzimpression.payload.dashboard.ApiRequestDashboard;
//import com.adz.adzimpression.payload.dashboard.DashboardResponse;
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.data.domain.Page;
//import org.springframework.data.jpa.repository.Query;
//
//import java.util.List;
//
//public interface DashboardService {
//
//
//   Page<DashboardResponse> dashboard(ApiRequestDashboard request , HttpServletRequest header_request, int page, int size);
//}


package com.adz.adzimpression.service.dashboardoverview;

import com.adz.adzimpression.payload.dashboard.ApiRequestDashboard;
import com.adz.adzimpression.payload.dashboard.DashboardResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DashboardService {


   List<DashboardResponse> dashboard(ApiRequestDashboard request , HttpServletRequest header_request);
}