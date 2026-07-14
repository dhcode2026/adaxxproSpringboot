package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.dayofweek.DayOfWeekRequest;
import com.adz.adzimpression.payload.dayofweek.DayOfWeekResponse;
import com.adz.adzimpression.service.dayofweek.DayOfWeekService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/dayofweek")
@RequiredArgsConstructor
public class DayOfWeekController {

    private final DayOfWeekService dayOfWeekService;
    @PostMapping
    public ResponseEntity<List<DayOfWeekResponse>> dayOfWeek(@RequestBody DayOfWeekRequest dayOfWeekRequest) {

        return ResponseEntity.ok(dayOfWeekService.dayOfWeek(dayOfWeekRequest));
    }
}
