package com.adz.adzimpression.controller;

import com.adz.adzimpression.payload.submenu.ApiRequestSubMenu;
import com.adz.adzimpression.payload.submenu.ApiResponseSubMenu;
import com.adz.adzimpression.service.submenu.SubMenuService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/subMenu")
@RequiredArgsConstructor
public class SubMenuController {

    private final SubMenuService subMenuService;


    @GetMapping("/getAllSubMenu")
    public ResponseEntity<ApiResponseSubMenu> getAllSubMenu()
    {
        return ResponseEntity.ok(subMenuService.getAllSubMenu());
    }

    @PostMapping("/createSubMenu")
    public ResponseEntity<ApiResponseSubMenu> createSubMenu(@RequestBody ApiRequestSubMenu subMenu, HttpServletRequest header)
    {
        return ResponseEntity.ok(subMenuService.createSubMenu(subMenu,header));
    }
}
