package com.saferoute.service;

import com.saferoute.dto.HazardRequest;
import com.saferoute.entity.Hazard;
import com.saferoute.entity.HazardStatus;
import com.saferoute.repository.HazardRepository;
import org.springframework.stereotype.Service;

@Service
public class HazardService {

    private final HazardRepository hazardRepository;

    public HazardService(HazardRepository hazardRepository) {
        this.hazardRepository = hazardRepository;
    }

    public Hazard createHazard(HazardRequest request) {

        Hazard hazard = new Hazard();

        hazard.setTitle(request.getTitle());
        hazard.setDescription(request.getDescription());
        hazard.setLatitude(request.getLatitude());
        hazard.setLongitude(request.getLongitude());
        hazard.setHazardType(request.getHazardType());
        hazard.setSeverity(request.getSeverity());
        hazard.setImageUrl(request.getImageUrl());

        hazard.setStatus(HazardStatus.REPORTED);

        return hazardRepository.save(hazard);
    }
}