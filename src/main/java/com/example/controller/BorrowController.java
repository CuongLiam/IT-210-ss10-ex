package com.example.controller;

import com.example.model.BorrowRequest;
import com.example.model.Equipment;
import com.example.service.BorrowService;
import com.example.service.EquipmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/borrow")
public class BorrowController {

    @Autowired
    private EquipmentService equipmentService;

    @Autowired
    private BorrowService borrowService;

    @GetMapping("/{id}")
    public String showForm(
            @PathVariable String id,
            Model model
    ) {

        Equipment equipment = equipmentService.findById(id);

        BorrowRequest request = new BorrowRequest();

        request.setEquipmentId(id);

        model.addAttribute("equipment", equipment);
        model.addAttribute("borrowRequest", request);

        return "borrow-form";
    }

    @PostMapping("/save")
    public String save(
            @Valid
            @ModelAttribute("borrowRequest")
            BorrowRequest request,

            BindingResult result,
            Model model,
            RedirectAttributes redirectAttributes
    ) {

        Equipment equipment = equipmentService
                .findById(request.getEquipmentId());

        if (request.getQuantity() != null &&
                equipment != null &&
                request.getQuantity() > equipment.getQuantity()) {

            result.rejectValue(
                    "quantity",
                    "error.quantity",
                    "Số lượng vượt quá tồn kho"
            );
        }

        if (result.hasErrors()) {

            model.addAttribute("equipment", equipment);

            return "borrow-form";
        }

        borrowService.save(request);

        redirectAttributes.addFlashAttribute(
                "success",
                "Đăng ký mượn thiết bị thành công!"
        );

        return "redirect:/";
    }

    @GetMapping("/admin")
    public String admin(Model model) {

        model.addAttribute(
                "requests",
                borrowService.getAll()
        );

        return "admin-request-list";
    }
}