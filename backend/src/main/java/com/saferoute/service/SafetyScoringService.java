
package com.saferoute.service;

import com.saferoute.entity.Hazard;
import com.saferoute.entity.HazardStatus;
import com.saferoute.entity.Severity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SafetyScoringService {

    public double calculateSafetyScore(List<Hazard> hazards) {

        double score = 100.0;

        for (Hazard hazard : hazards) {

            if (hazard.getStatus() == HazardStatus.RESOLVED ||
                    hazard.getStatus() == HazardStatus.REJECTED) {
                continue;
            }

            Severity severity = hazard.getSeverity();

            if (severity == Severity.LOW) {
                score -= 5;
            } else if (severity == Severity.MEDIUM) {
                score -= 10;
            } else if (severity == Severity.HIGH) {
                score -= 20;
            } else if (severity == Severity.CRITICAL) {
                score -= 30;
            }
        }

        return Math.max(0, score);
    }
}
