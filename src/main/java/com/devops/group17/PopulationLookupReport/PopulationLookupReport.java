package com.devops.group17.PopulationLookupReport;

/**
 * DTO for Specific Population Lookup Reports (Requirements 26 - 31).
 */
public class PopulationLookupReport {

    private String name;
    private String entityType;
    private long population;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEntityType() {
        return entityType;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public long getPopulation() {
        return population;
    }

    public void setPopulation(long population) {
        this.population = population;
    }
}
