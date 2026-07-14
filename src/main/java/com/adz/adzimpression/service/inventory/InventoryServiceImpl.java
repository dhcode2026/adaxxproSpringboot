package com.adz.adzimpression.service.inventory;

import com.adz.adzimpression.exception.ResourceNotFoundException;
import com.adz.adzimpression.model.Inventory;
import com.adz.adzimpression.model.ResourceType;
import com.adz.adzimpression.payload.addons.AddonsData;
import com.adz.adzimpression.payload.inventory.ApiRequestInventory;
import com.adz.adzimpression.payload.inventory.ApiResponseInventory;
import com.adz.adzimpression.payload.inventory.InformationInventory;
import com.adz.adzimpression.payload.inventory.InventoryData;
import com.adz.adzimpression.repository.InventoryRepository;
import com.adz.adzimpression.service.AuditLogService.AuditLogServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {


    private final InventoryRepository inventoryRepository;
    private final ModelMapper mapper;
    private final AuditLogServiceImpl auditLogService;

    @Override
    public ApiResponseInventory getAllInventory() {

        List<InformationInventory> informationInventories=inventoryRepository.findAll()
                .stream().map(this::mapToInfo).toList();
        return buildResponse(200,informationInventories,"Inventory retrieved successfully");
    }

    @Override
    public ApiResponseInventory createInventory(ApiRequestInventory apiRequestInventory, HttpServletRequest header) {

        Inventory savedInventory=inventoryRepository.save(mapper.map(apiRequestInventory,Inventory.class));
        auditLogService.auditlogsave("Inventory",savedInventory.getInventoryId(), Long.valueOf(header.getHeader("userId")),"Created",apiRequestInventory);
        return buildResponse(201,Collections.singletonList(mapToInfo(savedInventory)),"Inventory created successfully");
    }

    @Override
    public ApiResponseInventory getInventoryById(Long inventoryId) {

        Inventory inventory=findByIdOrThrow(inventoryId);
        return buildResponse(200,Collections.singletonList(mapToInfo(inventory)),"Inventory retrieved successfully");
    }

    @Override
    public ApiResponseInventory updateInventoryById(Long inventoryId, ApiRequestInventory apiRequestInventory,HttpServletRequest header) {

        Inventory inventory=findByIdOrThrow(inventoryId);
        inventory.setName(apiRequestInventory.getName());
        inventory.setDomains(apiRequestInventory.getDomains());
        inventory.setListType(apiRequestInventory.getListType());
        Inventory savedInventory=inventoryRepository.save(inventory);
        auditLogService.auditlogsave("Inventory",savedInventory.getInventoryId(), Long.valueOf(header.getHeader("userId")),"Updated",apiRequestInventory);
        return buildResponse(200,Collections.singletonList(mapToInfo(savedInventory)),"Inventory updated successfully");
    }

    @Override
    public ApiResponseInventory deleteInventoryById(Long inventoryId,HttpServletRequest header) {

        Inventory inventory=findByIdOrThrow(inventoryId);
        inventoryRepository.delete(inventory);
        auditLogService.auditlogsave("Inventory",inventoryId, Long.valueOf(header.getHeader("userId")),"Deleted",inventoryId);

        return buildResponse(200,Collections.singletonList(mapToInfo(inventory)),"Inventory deleted successfully");
    }

    @Override
    public ApiResponseInventory uploadFile(Long inventoryId, MultipartFile file,HttpServletRequest header) {

        Inventory inventory=findByIdOrThrow(inventoryId);

        try {
            inventory.setFileData(file.getBytes());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Inventory savedInventory=inventoryRepository.save(inventory);
        auditLogService.auditlogsave("Inventory",inventoryId, Long.valueOf(header.getHeader("userId")),"Updated",inventoryId);

        return buildResponse(200,Collections.singletonList(mapToInfo(savedInventory)),"Inventory uploaded successfully");

    }

    @Override
    public byte[] downloadFile(Long inventoryId) {

        Inventory inventory=findByIdOrThrow(inventoryId);
        return inventory.getFileData();

    }

    private InformationInventory  mapToInfo(Inventory inventory)
    {
        return mapper.map(inventory, InformationInventory.class);
    }

    private Inventory findByIdOrThrow(Long inventoryId) {
        return inventoryRepository.findById(inventoryId)
                .orElseThrow(() -> new ResourceNotFoundException(404, ResourceType.INVENTORY, "Inventory not found."));
    }

    private ApiResponseInventory buildResponse(int statusCode, List<InformationInventory> data, String message)
    {
        return new ApiResponseInventory(statusCode,new InventoryData(data==null?Collections.emptyList():data),message);
    }
}
