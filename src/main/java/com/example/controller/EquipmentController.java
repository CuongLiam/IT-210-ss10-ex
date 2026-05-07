package com.example.controller;

import com.example.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class EquipmentController {

    @Autowired
    private EquipmentService equipmentService;

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute(
                "equipments",
                equipmentService.getAll()
        );

        return "equipment-list";
    }
}