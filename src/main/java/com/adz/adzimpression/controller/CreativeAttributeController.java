package com.adz.adzimpression.controller;
import com.adz.adzimpression.payload.creativeattributes.ApiRequestCreativeAttribute;
import com.adz.adzimpression.payload.creativeattributes.ApiResponseCreativeAttribute;
import com.adz.adzimpression.service.creativeattribute.CreativeAttributeService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.method.P;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/creativeAttributes")
@RequiredArgsConstructor
public class CreativeAttributeController {
    private final CreativeAttributeService creativeAttributeService;
    @GetMapping("/getAllCreativeAttributes")
    public ResponseEntity<ApiResponseCreativeAttribute> getAllCreativeAttributes()
    {
        return ResponseEntity.ok(creativeAttributeService.getAllCreativeAttributes());
    }

    @PostMapping("/createCreativeAttribute")
    public ResponseEntity<ApiResponseCreativeAttribute> createCreativeAttribute(@RequestBody ApiRequestCreativeAttribute apiRequestCreativeAttribute, HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(creativeAttributeService.createCreativeAttribute(apiRequestCreativeAttribute,header));
    }
}
