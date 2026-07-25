package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.kibanaformula.ApiRequestKibanaFormulaArchived;
import com.adz.adzimpression.payload.kibanaformula.ApiResponseKibanaFormulaArchived;
import com.adz.adzimpression.payload.kibanaformula.SummaryDailyDTO;
import com.adz.adzimpression.payload.kibanaformula.SummaryHourlyDTO;
import com.adz.adzimpression.service.kibanaformulaarchived.KibanaFormulaArchivedService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/kibanaFormulaArchived")
@RequiredArgsConstructor
public class KibanaFormulaArchivedController {

    private final KibanaFormulaArchivedService kibanaFormulaArchivedService;

    @GetMapping("/getAllkibanaFormulaArchived")
    public ResponseEntity<ApiResponseKibanaFormulaArchived>  getAllKibanaFormula()
    {
        return ResponseEntity.ok(kibanaFormulaArchivedService.getAllKibanaFormula());
    }

    @PostMapping("/getKibanaFormulaArchivedFilter")
    public ResponseEntity<Page<SummaryDailyDTO>> getKibanaFormulaArchivedFilter(
            @RequestBody ApiRequestKibanaFormulaArchived apiRequestKibanaFormulaArchived,HttpServletRequest request, @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size)
    {
       if(apiRequestKibanaFormulaArchived.isDetailReport()==true)
       {
           return ResponseEntity.ok(
                   kibanaFormulaArchivedService.getKibanaFormulaArchivedFilterDetails(apiRequestKibanaFormulaArchived,request,page,size)
                   );
       }
        return ResponseEntity.ok(
                kibanaFormulaArchivedService.getKibanaFormulaArchivedFilter(apiRequestKibanaFormulaArchived,page, size)
        );
    }

    @PostMapping("/getKibanaFormulaHourlyFilter")
    public ResponseEntity<List<SummaryHourlyDTO>> getKibanaFormulaHourlyFilter(
            @RequestBody ApiRequestKibanaFormulaArchived apiRequestKibanaFormulaArchived,HttpServletRequest request)
    {
        return ResponseEntity.ok(
                kibanaFormulaArchivedService.getKibanaFormulaHourlyFilter(apiRequestKibanaFormulaArchived, request)
        );

    }
}
