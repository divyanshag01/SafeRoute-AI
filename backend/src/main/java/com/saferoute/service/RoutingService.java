
package com.saferoute.service;
import com.saferoute.entity.Hazard;
import com.saferoute.entity.HazardStatus;
import java.util.List;
import com.saferoute.repository.HazardRepository;
import org.springframework.stereotype.Service;

@Service
public class RoutingService {

    private final HazardRepository hazardRepository;
    private final SafetyScoringService safetyScoringService;

    public RoutingService(HazardRepository hazardRepository, SafetyScoringService safetyScoringService) {

        this.hazardRepository = hazardRepository;
        this.safetyScoringService = safetyScoringService;
    }
    public List<Hazard> getActiveHazards() {

        return hazardRepository.findAll()
                .stream()
                .filter(hazard -> hazard.getStatus() != HazardStatus.RESOLVED &&
                                hazard.getStatus() != HazardStatus.REJECTED)
                .toList();
    }
}
