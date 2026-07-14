package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.inventory.ApiRequestInventory;
import com.adz.adzimpression.payload.inventory.ApiResponseInventory;
import com.adz.adzimpression.service.inventory.InventoryService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping("/getAllInventory")
    public ResponseEntity<ApiResponseInventory> getAllInventory()
    {
       return  ResponseEntity.ok(inventoryService.getAllInventory());
    }

    @PostMapping("/createInventory")
    public ResponseEntity<ApiResponseInventory>  createInventory(@RequestBody ApiRequestInventory apiRequestInventory, HttpServletRequest header)
    {
        return   ResponseEntity.status(HttpStatus.CREATED).body(inventoryService.createInventory(apiRequestInventory,header));
    }

    @GetMapping("/getInventoryById/{inventoryId}")
    public ResponseEntity<ApiResponseInventory> getInventoryById(@PathVariable Long inventoryId)
    {
      return ResponseEntity.ok(inventoryService.getInventoryById(inventoryId));
    }

    @PutMapping("/updateInventoryById/{inventoryId}")
    public ResponseEntity<ApiResponseInventory> updateInventoryById(@PathVariable Long inventoryId,@RequestBody ApiRequestInventory apiRequestInventory, HttpServletRequest header)
    {
        return  ResponseEntity.ok(inventoryService.updateInventoryById(inventoryId,apiRequestInventory,header));
    }

    @DeleteMapping("/deleteInventoryById/{inventoryId}")
    public ResponseEntity<ApiResponseInventory> deleteInventoryById(@PathVariable Long inventoryId, HttpServletRequest header)
    {
      return   ResponseEntity.ok(inventoryService.deleteInventoryById(inventoryId,header));
    }


    @PostMapping(
            value = "/uploadFile/{inventoryId}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<ApiResponseInventory> uploadFile(@PathVariable Long inventoryId,@RequestParam("file") MultipartFile file, HttpServletRequest header)
    {
        return ResponseEntity.ok(inventoryService.uploadFile(inventoryId,file,header));

    }

    @GetMapping("/downloadFile/{inventoryId}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable Long inventoryId)
    {
        byte[] file=inventoryService.downloadFile(inventoryId);
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"domain-list-file\"")
                .body(file);
    }
}
