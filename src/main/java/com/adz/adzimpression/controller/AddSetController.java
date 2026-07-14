package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.addset.ApiRequestAddSet;
import com.adz.adzimpression.payload.addset.ApiResponseAddSet;
import com.adz.adzimpression.service.addset.AddSetService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/addset")
@AllArgsConstructor
public class AddSetController {

    private AddSetService addSetService;

    @GetMapping("/getAllAddSet")
    public ResponseEntity<ApiResponseAddSet> getAllAddSet()
    {
        return ResponseEntity.status(HttpStatus.OK).body(addSetService.getAllAddSet());
    }

    @PostMapping("/createAddSet")
    public ResponseEntity<ApiResponseAddSet> createAddSet(@RequestBody ApiRequestAddSet apiRequestAddSet, HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(addSetService.createAddSet(apiRequestAddSet,header));
    }

    @GetMapping("/getAddSetById/{addSetId}")
    public ResponseEntity<ApiResponseAddSet> getAddSetById(@PathVariable Long addSetId)
    {
        return ResponseEntity.status(HttpStatus.OK).body(addSetService.getAddSetById(addSetId));
    }

    @PutMapping("/updateAddSetById/{addSetId}")
    public ResponseEntity<ApiResponseAddSet> updateAddSetById(@PathVariable Long addSetId,@RequestBody ApiRequestAddSet apiRequestAddSet,HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.OK).body(addSetService.updateAddSetById(addSetId,apiRequestAddSet,header));
    }

    @DeleteMapping("deleteAddSetById/{addSetId}")
    public ResponseEntity<ApiResponseAddSet> deleteAddSetById(@PathVariable Long addSetId,HttpServletRequest header)
    {
        return ResponseEntity.status(HttpStatus.OK).body(addSetService.deleteAddSetById(addSetId,header));
    }
}
