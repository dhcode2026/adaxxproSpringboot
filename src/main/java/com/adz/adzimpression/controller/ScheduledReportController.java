package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.scheduledreport.ScheduledReportRequest;
import com.adz.adzimpression.payload.scheduledreport.ScheduledReportResponse;
import com.adz.adzimpression.service.scheduledreport.ScheduledReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/schedulereport")
@Slf4j
public class ScheduledReportController {

    private final ScheduledReportService scheduledReportService;

    @Autowired
    public ScheduledReportController(ScheduledReportService scheduledReportService) {
        this.scheduledReportService = scheduledReportService;
    }

    @PostMapping("/create")
    public ResponseEntity<ScheduledReportResponse> createSchedule(
            @RequestBody ScheduledReportRequest req,
            @RequestHeader(value = "user_id", required = false) Long userIdHeader,
            @RequestHeader(value = "userid", required = false) Long userIdHeaderAlt) {

        Long userId = userIdHeader != null ? userIdHeader : userIdHeaderAlt;
        if (userId == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        ScheduledReportResponse resp = scheduledReportService.createSchedule(req, userId);
        return new ResponseEntity<>(resp, HttpStatus.CREATED);
}

    @GetMapping("/list")
    public ResponseEntity<Page<ScheduledReportResponse>> listSchedules(
            @RequestHeader(value = "user_id", required = false) Long userIdHeader,
            @RequestHeader(value = "userid", required = false) Long userIdHeaderAlt,
            @RequestParam int size , @RequestParam int page) {

        Long userId = userIdHeader != null ? userIdHeader : userIdHeaderAlt;
        if (userId == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        Page<ScheduledReportResponse> schedules = scheduledReportService.getSchedulesByUser(userId,page,size);
        return new ResponseEntity<>(schedules, HttpStatus.OK);
    }

    @PutMapping("/status/{scheduleId}")
    public ResponseEntity<ScheduledReportResponse> updateScheduleStatus(
            @PathVariable("scheduleId") Long scheduleId,
            @RequestBody Map<String, Integer> payload,
            @RequestHeader(value = "user_id", required = false) Long userIdHeader,
            @RequestHeader(value = "userid", required = false) Long userIdHeaderAlt) {

        Integer status = payload != null ? payload.get("status") : null;
        if (status == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        Long userId = userIdHeader != null ? userIdHeader : userIdHeaderAlt;
        if (userId == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        ScheduledReportResponse resp = scheduledReportService.updateStatus(scheduleId, status, userId);
        return new ResponseEntity<>(resp, HttpStatus.OK);
    }
}
