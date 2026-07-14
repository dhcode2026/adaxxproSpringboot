package com.adz.adzimpression.controller;

import com.adz.adzimpression.model.PublishInventory;
import com.adz.adzimpression.repository.PublishInventoryRepository;
import com.adz.adzimpression.service.kibana.kibabapublisher.KibanaPublisher;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDate;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/kibanaPublisher")
@AllArgsConstructor
public class KibanaPublisherController {

    private KibanaPublisher kibanaPublisher;
    private PublishInventoryRepository publishInventoryRepository;



    @GetMapping("/getAllkibanaPublisherRecord")
    public ResponseEntity<String> getAllKibanaPublisherRecord()
    {
        LocalDate today = LocalDate.now();

        boolean alreadyRun = publishInventoryRepository.existsByExecutionDate(today);
        List<PublishInventory> publishInventory=publishInventoryRepository.findAll();

        if(alreadyRun && !publishInventory.isEmpty())
        {
            return ResponseEntity
                    .status(429)
                    .body("API already executed today");
        }
        else
        {
            kibanaPublisher.callExternalApi();
            return ResponseEntity.ok().body("Success");
        }
    }
}
