
package com.saferoute.dto;

public class RouteOption {

    private String routeType;
    private Double distanceKm;
    private Double estimatedTimeMinutes;
    private Double safetyScore;

    public RouteOption() {
    }

    public RouteOption(String routeType, Double distanceKm,
                       Double estimatedTimeMinutes, Double safetyScore) {
        this.routeType = routeType;
        this.distanceKm = distanceKm;
        this.estimatedTimeMinutes = estimatedTimeMinutes;
        this.safetyScore = safetyScore;
    }

    public String getRouteType() {
        return routeType;
    }

    public void setRouteType(String routeType) {
        this.routeType = routeType;
    }

    public Double getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(Double distanceKm) {
        this.distanceKm = distanceKm;
    }

    public Double getEstimatedTimeMinutes() {
        return estimatedTimeMinutes;
    }

    public void setEstimatedTimeMinutes(Double estimatedTimeMinutes) {
        this.estimatedTimeMinutes = estimatedTimeMinutes;
    }

    public Double getSafetyScore() {
        return safetyScore;
    }

    public void setSafetyScore(Double safetyScore) {
        this.safetyScore = safetyScore;
    }
}
