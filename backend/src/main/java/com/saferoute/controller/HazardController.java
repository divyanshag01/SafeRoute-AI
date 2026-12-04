package com.saferoute.controller;

import com.saferoute.dto.HazardRequest;
import com.saferoute.entity.Hazard;
import com.saferoute.service.HazardService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/hazards")
public class HazardController {

    private final HazardService hazardService;

    public HazardController(HazardService hazardService) {
        this.hazardService = hazardService;
    }

    @PostMapping
    public ResponseEntity<Hazard> createHazard(
            @Valid @RequestBody HazardRequest request) {

        Hazard createdHazard = hazardService.createHazard(request);

        return new ResponseEntity<>(createdHazard, HttpStatus.CREATED);
    }
}