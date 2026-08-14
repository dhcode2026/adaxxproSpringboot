package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.onetimereport.ApiRequestReport;
import com.adz.adzimpression.payload.onetimereport.OneTimeReportResponse;
import com.adz.adzimpression.service.onetimereportservice.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.core.io.Resource;
import org.springframework.core.io.PathResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.nio.file.Path;
import java.util.List;



@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/report")
@Slf4j
public class OneTimeReportController {

    private final ReportService reportService;

    @Autowired
    public OneTimeReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @PostMapping("/otrcreate")
    public ResponseEntity<ApiRequestReport> createReport(
            @RequestBody ApiRequestReport reportDto,
            @RequestHeader(value = "user_id", required = false) Long userIdHeader,
            @RequestHeader(value = "userid", required = false) Long userIdHeaderAlt) {

        Long userId = userIdHeader != null ? userIdHeader : userIdHeaderAlt;
        reportService.processReport(reportDto, userId);

        return new ResponseEntity<>(reportDto, HttpStatus.CREATED);
    }

    @GetMapping("/getonetimereport")
    public ResponseEntity<Page<OneTimeReportResponse>> getOneTimeReport(
            @RequestHeader(value = "user_id", required = false) Long userIdHeader,
            @RequestHeader(value = "userid", required = false) Long userIdHeaderAlt,
            @RequestParam int size , @RequestParam int page
    ) {

        Long userId = userIdHeader != null ? userIdHeader : userIdHeaderAlt;
        if (userId == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        Page<OneTimeReportResponse> reports = reportService.getReportsByUser(userId,page,size);
        return new ResponseEntity<>(reports, HttpStatus.OK);
    }

    @GetMapping("/download/{reportId}")
    public ResponseEntity<Resource> downloadReport(
            @PathVariable("reportId") Long reportId,
            @RequestHeader(value = "user_id", required = false) Long userIdHeader,
            @RequestHeader(value = "userid", required = false) Long userIdHeaderAlt) {

        Long userId = userIdHeader != null ? userIdHeader : userIdHeaderAlt;
        if (userId == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Path path = reportService.getReportFilePath(reportId, userId);
        Resource resource = new PathResource(path);

        String filename = path.getFileName().toString();

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("text/csv"))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .body(resource);
    }
}
