package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.kibanatotalbiddata.ApiResponseKibanaTotalBidData;
import com.adz.adzimpression.service.kibanatotalbiddata.KibanaTotalBidDataService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/kibanaTotalBidData")
@RequiredArgsConstructor
public class KibanaTotalBidDataController {

    private final KibanaTotalBidDataService kibanaTotalBidDataService;

    @GetMapping("/getAllKibanaTotalBidData")
    public ResponseEntity<ApiResponseKibanaTotalBidData>  getAllKibanaTotalBidData()
    {
        return ResponseEntity.ok(kibanaTotalBidDataService.getAllKibanaTotalBidData());
    }
}
