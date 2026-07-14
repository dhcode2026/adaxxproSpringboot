package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.evaluationperiod.ApiRequestEvaluationPeriod;
import com.adz.adzimpression.payload.evaluationperiod.ApiResponseEvaluationPeriod;
import com.adz.adzimpression.service.evaluationperiod.EvaluationPeriodService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/evaluationPeriod")
@RequiredArgsConstructor
public class EvaluationPeriodController {

    private final EvaluationPeriodService evaluationPeriodService;

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @GetMapping("/getAllEvaluationPeriod")
    public ResponseEntity<ApiResponseEvaluationPeriod> getAllEvaluationPeriod()
    {
       return  ResponseEntity.ok(evaluationPeriodService.getAllEvaluationPeriod());
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @PostMapping("/createEvaluationPeriod")
    public ResponseEntity<ApiResponseEvaluationPeriod> createEvaluationPeriod(@RequestBody ApiRequestEvaluationPeriod apiRequestEvaluationPeriod, HttpServletRequest header)
    {
      return ResponseEntity.status(HttpStatus.CREATED).body(evaluationPeriodService.createEvaluationPeriod(apiRequestEvaluationPeriod,header));
    }
}
