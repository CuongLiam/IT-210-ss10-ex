package com.example.service;

import com.example.model.Equipment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EquipmentService {

    private final List<Equipment> equipments = new ArrayList<>();

    public EquipmentService() {

        equipments.add(new Equipment(
                "E01",
                "Màn hình Dell",
                "https://via.placeholder.com/250",
                5
        ));

        equipments.add(new Equipment(
                "E02",
                "HDMI Cable",
                "https://via.placeholder.com/250",
                10
        ));

        equipments.add(new Equipment(
                "E03",
                "Arduino Board",
                "https://via.placeholder.com/250",
                7
        ));
    }

    public List<Equipment> getAll() {
        return equipments;
    }

    public Equipment findById(String id) {

        return equipments.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}