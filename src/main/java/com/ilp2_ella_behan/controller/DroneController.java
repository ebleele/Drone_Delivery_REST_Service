package com.ilp2_ella_behan.controller;

import com.ilp2_ella_behan.data.type.Drone;
import com.ilp2_ella_behan.service.IlpDroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class DroneController {
    @Autowired
    private IlpDroneService ilpDroneService;

    @GetMapping("/dronesWithCooling/{state}")
    public List<String> dronesWithCooling(@PathVariable("state") boolean state) {
        return ilpDroneService.getDroneIdsWithCooling(state);
    }

    @GetMapping("/droneDetails/{id}")
    public ResponseEntity<Drone> droneDetails(@PathVariable("id") int id) {
        return ilpDroneService.getDroneById(String.valueOf(id)).map(ResponseEntity::ok)
                .orElseGet(()-> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}
