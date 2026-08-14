package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.domainlist.ApiRequestDomainList;
import com.adz.adzimpression.payload.domainlist.ApiResponseDomainList;
import com.adz.adzimpression.payload.domainlist.InformationDomainList;
import com.adz.adzimpression.service.domainlist.DomainListService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/domainList")
@RequiredArgsConstructor
public class DomainListController {
    private final DomainListService domainListService;

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @GetMapping("/getAllDomainList")
    public ResponseEntity<Page<InformationDomainList>> getAllDomainList(@RequestParam int page , @RequestParam int size)
    {
        return ResponseEntity.ok(domainListService.getAllDomainList(page,size));
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @PostMapping("/createDomainList")
    public ResponseEntity<ApiResponseDomainList> createDomainList(@RequestBody ApiRequestDomainList apiRequestDomainList, HttpServletRequest httpServletRequest)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(domainListService.createDomainList(apiRequestDomainList,httpServletRequest));
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @GetMapping("/getDomainListById/{domainListId}")
    public ResponseEntity<ApiResponseDomainList> getDomainListById(@PathVariable Long domainListId)
    {
      return  ResponseEntity.ok(domainListService.getDomainListById(domainListId));
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @PutMapping("/updateDomainListById/{domainListId}")
    public ResponseEntity<ApiResponseDomainList> updateDomainListById(@PathVariable Long domainListId,@RequestBody ApiRequestDomainList apiRequestDomainList,HttpServletRequest httpServletRequest)
    {
       return  ResponseEntity.ok(domainListService.updateDomainListById(domainListId,apiRequestDomainList,httpServletRequest));
    }

    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @DeleteMapping("/deleteDomainListById/{domainListId}")
    public ResponseEntity<ApiResponseDomainList> deleteDomainListById(@PathVariable Long domainListId,HttpServletRequest httpServletRequest)
    {
      return ResponseEntity.ok(domainListService.deleteDomainListById(domainListId,httpServletRequest));
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @PostMapping("/uploadFile/{domainListId}")
    public ResponseEntity<ApiResponseDomainList> uploadFile(@PathVariable Long domainListId,@RequestParam("file") MultipartFile file,HttpServletRequest httpServletRequest)
    {
        return  ResponseEntity.ok(domainListService.uploadFile(domainListId,file,httpServletRequest));
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','MASTER_ADMIN')")
    @GetMapping("/downloadFile/{domainListId}")
    public ResponseEntity<byte[]> downloadFile(@PathVariable Long domainListId) {

         byte[] file = domainListService.downloadFile(domainListId);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"domain-list-file\"")
                .body(file);
    }


}
