package com.adz.adzimpression.controller;


import com.adz.adzimpression.payload.auditinglog.ApiResponseAuditingLog;
import com.adz.adzimpression.payload.auditinglog.AuditinglogDatewiseRequest;
import com.adz.adzimpression.service.AuditLogService.AuditLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequiredArgsConstructor
public class AuditingLogController {
    @Autowired
    private AuditLogService auditLogService;

    @PostMapping("/getalllog")
    public ResponseEntity<ApiResponseAuditingLog> getallauditinglogs(@RequestBody AuditinglogDatewiseRequest auditinglogDatewiseRequest )
    {
        return ResponseEntity.status(HttpStatus.OK).body(auditLogService.getalllogs(auditinglogDatewiseRequest));
    }




}
