package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.menu.ApiRequestMenu;
import com.adz.adzimpression.payload.menu.ApiResponseMenu;
import com.adz.adzimpression.service.menu.MenuService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/menu")
@RequiredArgsConstructor
public class MenuController {

    private final MenuService menuService;

    @GetMapping("/getAllMenu")
    public ResponseEntity<ApiResponseMenu> getAllMenu()
    {
        return ResponseEntity.ok(menuService.getAllMenu());
    }

    @PostMapping("/createMenu")
    public ResponseEntity<ApiResponseMenu> createMenu(@RequestBody ApiRequestMenu menu, HttpServletRequest header)
    {
        return ResponseEntity.ok(menuService.createMenu(menu,header));
    }
}
