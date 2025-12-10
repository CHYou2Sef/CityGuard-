package com.cityguard.rest.model;

public enum IncidentType {
    // Infrastructure
    POTHOLE("Pothole"),
    STREET_LIGHTING("Street Lighting Issue"),
    WATER_LEAK("Water Leak"),
    SEWAGE_ISSUE("Sewage Problem"),

    // Safety & Security
    FIRE("Fire"),
    ACCIDENT("Traffic Accident"),
    VANDALISM("Vandalism"),
    ILLEGAL_DUMPING("Illegal Dumping"),

    // Environment
    POLLUTION("Pollution"),
    TREE_FALLEN("Fallen Tree"),
    FLOOD("Flooding"),

    // Public Services
    GARBAGE_COLLECTION("Garbage Collection Issue"),
    STRAY_ANIMALS("Stray Animals"),
    NOISE_COMPLAINT("Noise Complaint");

    private final String displayName;

    IncidentType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
