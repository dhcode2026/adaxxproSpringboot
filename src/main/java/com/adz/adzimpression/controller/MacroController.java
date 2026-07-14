package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.macro.ApiRequestMacro;
import com.adz.adzimpression.payload.macro.ApiResponseMacro;
import com.adz.adzimpression.service.macro.MacroService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/macro")
@RequiredArgsConstructor
public class MacroController {

    private final MacroService macroService;

    @GetMapping("/getAllMacro")
    public ResponseEntity<ApiResponseMacro> getAllMacro()
    {
        return ResponseEntity.ok(macroService.getAllMacro());
    }

    @PostMapping("/createMacro")
    public ResponseEntity < ApiResponseMacro> createMacro(@RequestBody ApiRequestMacro requestMacro, HttpServletRequest header) {
        return ResponseEntity.status(HttpStatus.CREATED).body(macroService.createMacro(requestMacro,header));
    }
}
