package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.publishinventoryarchive.ApiRequestPublishInventoryArchived;
import com.adz.adzimpression.payload.publishinventoryarchive.ApiResponsePublishInventoryArchive;
import com.adz.adzimpression.service.publishinventoryarchive.PublishInventoryArchiveService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/publishInventoryArchive")
@RequiredArgsConstructor
public class PublishInventoryArchiveController {

    private final PublishInventoryArchiveService publishInventoryArchiveService;

    @PostMapping("/getAllPublishInventoryArchive")
    public ResponseEntity<ApiResponsePublishInventoryArchive> getAllPublishInventoryArchive(@RequestBody ApiRequestPublishInventoryArchived apiRequestPublishInventoryArchived)
    {
        return ResponseEntity.ok(publishInventoryArchiveService.getAllPublishInventoryArchive(apiRequestPublishInventoryArchived));
    }


}
