package com.devops.group17.PopulationLookupReport;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("PopulationLookupReport Unit Test")
class PopulationLookupReportTest {

    @Test
    @DisplayName("Initializes fields to default values")
    void testDefaultValues() {
        PopulationLookupReport report = new PopulationLookupReport();

        assertNull(report.getName());
        assertNull(report.getContinent());
        assertNull(report.getRegion());
        assertNull(report.getCountry());
        assertNull(report.getDistrict());
        assertNull(report.getCity());
        assertNull(report.getCountryCode());
        assertEquals(0L, report.getPopulation());
    }

    @Test
    @DisplayName("Getters and setters store and return every field value")
    void testGettersAndSetters() {
        PopulationLookupReport report = new PopulationLookupReport();

        report.setName("Los Angeles");
        report.setContinent("North America");
        report.setRegion("North America");
        report.setCountry("United States");
        report.setDistrict("California");
        report.setCity("Los Angeles");
        report.setCountryCode("USA");
        report.setPopulation(3694820L);

        assertEquals("Los Angeles", report.getName());
        assertEquals("North America", report.getContinent());
        assertEquals("North America", report.getRegion());
        assertEquals("United States", report.getCountry());
        assertEquals("California", report.getDistrict());
        assertEquals("Los Angeles", report.getCity());
        assertEquals("USA", report.getCountryCode());
        assertEquals(3694820L, report.getPopulation());
    }
}
