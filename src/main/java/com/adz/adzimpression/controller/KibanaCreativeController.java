package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.kibanacreative.ApiRequestKibanaCreative;
import com.adz.adzimpression.payload.kibanacreative.KibanaCreativeDTO;
import com.adz.adzimpression.service.kibanacreative.KibanaCreativeService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/kibanaCreative")
@RequiredArgsConstructor
public class KibanaCreativeController {

    private final KibanaCreativeService kibanaCreativeService;

    @PostMapping("/getkibanaCreative")
    public  ResponseEntity<Page<?>> getKibanaCreative(@RequestBody ApiRequestKibanaCreative request, HttpServletRequest header_request, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size)
    {
        return ResponseEntity.ok(kibanaCreativeService.getKibanaCreative(request,header_request, page, size));
    }
}
