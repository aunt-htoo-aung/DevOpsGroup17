package com.devops.group17.PopulationLookupReport;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("PopulationLookupReport DTO Unit Tests")
class PopulationLookupReportTest {

    @Test
    @DisplayName("Default constructor initializes fields to default values")
    void testDefaultValues() {
        PopulationLookupReport report = new PopulationLookupReport();

        assertNull(report.getName());
        assertNull(report.getEntityType());
        assertEquals(0L, report.getPopulation());
    }

    @Test
    @DisplayName("Getters and setters store and return all fields accurately")
    void testGettersAndSetters() {
        PopulationLookupReport report = new PopulationLookupReport();
        report.setName("Japan");
        report.setEntityType("Country");
        report.setPopulation(126714000L);

        assertEquals("Japan", report.getName());
        assertEquals("Country", report.getEntityType());
        assertEquals(126714000L, report.getPopulation());
    }
}
