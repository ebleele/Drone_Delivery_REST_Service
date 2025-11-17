package com.ilp2_ella_behan.controller;

import com.ilp2_ella_behan.service.IlpDroneService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

public class DroneController {
    private final IlpDroneService ilpDroneService;

    public DroneController(IlpDroneService ilpDroneService) {
        this.ilpDroneService = ilpDroneService;
    }

    @GetMapping("/dronesWithCooling/{state}")
    public List<String> dronesWithCooling(@PathVariable("state") boolean state) {
        return ilpDroneService.getDroneIdsWithCooling(state);
    }
}
