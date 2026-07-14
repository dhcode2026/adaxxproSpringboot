package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.impressionctr.ImpCtrRequestDashboard;
import com.adz.adzimpression.payload.impressionctr.ImpressionCtrResponse;
import com.adz.adzimpression.service.impressionctr.ImpressionCtrService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/impressionctr")
@RequiredArgsConstructor
public class ImpressionCtrController {
    private final ImpressionCtrService impressionCtrService;

    @PostMapping
    public ResponseEntity<List<ImpressionCtrResponse>>impressionctr(@RequestBody ImpCtrRequestDashboard request) {
        return ResponseEntity.ok(impressionCtrService.impressionctr(request));
    }
}
