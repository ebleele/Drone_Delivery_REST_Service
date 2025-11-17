package com.ilp2_ella_behan.controller;

import com.ilp2_ella_behan.service.IlpDroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DroneController {
    @Autowired
    private IlpDroneService ilpDroneService;

    @GetMapping("api/v1/dronesWithCooling/{state}")
    public List<String> dronesWithCooling(@PathVariable("state") boolean state) {
        return ilpDroneService.getDroneIdsWithCooling(state);
    }
}
