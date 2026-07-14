package com.adz.adzimpression.service.inventory;

import com.adz.adzimpression.payload.inventory.ApiRequestInventory;
import com.adz.adzimpression.payload.inventory.ApiResponseInventory;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;

public interface InventoryService {
    ApiResponseInventory getAllInventory();

    ApiResponseInventory createInventory(ApiRequestInventory apiRequestInventory, HttpServletRequest header);

    ApiResponseInventory getInventoryById(Long inventoryId);

    ApiResponseInventory updateInventoryById(Long inventoryId, ApiRequestInventory apiRequestInventory, HttpServletRequest header);

    ApiResponseInventory deleteInventoryById(Long inventoryId, HttpServletRequest header);

    ApiResponseInventory uploadFile(Long inventoryId, MultipartFile file, HttpServletRequest header);

    byte[] downloadFile(Long inventoryId);
}
