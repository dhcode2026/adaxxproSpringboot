package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.addons.ApiRequestAddons;
import com.adz.adzimpression.payload.addons.ApiResponseAddons;
import com.adz.adzimpression.service.addons.AddonsService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/addons")
@AllArgsConstructor
public class AddonsController {


       private AddonsService addonsService;

        @PostMapping("/createAddons")
	    public ResponseEntity<ApiResponseAddons> createAddons(@RequestBody ApiRequestAddons apiRequestAddons, HttpServletRequest header) {

	        return ResponseEntity.status(HttpStatus.CREATED).body(addonsService.createAddons(apiRequestAddons,header));
	    }

	    @GetMapping("/getAllAddons")
	    public ResponseEntity<ApiResponseAddons> getAllAddons()
        {
            return ResponseEntity.status(HttpStatus.OK).body(addonsService.getAllAddons());
	    }

        @GetMapping("/getAddonsById/{addonsId}")
	    public ResponseEntity<ApiResponseAddons> getAddonsById(@PathVariable Long addonsId) {

	        return ResponseEntity.status(HttpStatus.OK).body(addonsService.getAddonsById(addonsId));
	    }

	    @DeleteMapping("/deleteAddonsBYId/{addonsId}")
	    public ResponseEntity<ApiResponseAddons> deleteAddonsBYId(@PathVariable Long addonsId,HttpServletRequest header) {

           return ResponseEntity.status(HttpStatus.OK).body(addonsService.deleteAddonsById(addonsId,header));
	    }

        @PutMapping("/updateAddonsById/{addonsId}")
        public ResponseEntity<ApiResponseAddons> updateAddonsById(@PathVariable Long addonsId,@RequestBody ApiRequestAddons apiRequestAddons,HttpServletRequest header)
        {
           return ResponseEntity.status(HttpStatus.OK).body(addonsService.updateAddonsById(addonsId,apiRequestAddons,header));
        }


        @GetMapping("/getBYDateRange")
        public ResponseEntity<ApiResponseAddons> getBYDateRange(
                @RequestParam(name = "startDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date startDate,
                @RequestParam(name = "endDate",required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date endDate
        )
        {
            return ResponseEntity.status(HttpStatus.OK).body(addonsService.getBYDateRange(startDate,endDate));
        }
}