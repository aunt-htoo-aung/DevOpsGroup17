package com.devops.group17.PopulationLookupReport;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("PopulationLookupReportService Unit Tests")
class PopulationLookupReportServiceTest {

    @Mock
    private PopulationLookupReportDAO mockDao;

    private PopulationLookupReportService service;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    void setUp() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        service = new PopulationLookupReportService(mockDao);
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    private PopulationLookupReport report(String name, String type, long pop) {
        PopulationLookupReport r = new PopulationLookupReport();
        r.setName(name);
        r.setEntityType(type);
        r.setPopulation(pop);
        return r;
    }

    @Test
    void testDisplayAllSpecificLookups() {
        when(mockDao.getWorldPopulation()).thenReturn(Optional.of(report("World", "World", 6078749450L)));
        when(mockDao.getContinentPopulation("Asia")).thenReturn(Optional.of(report("Asia", "Continent", 3705025700L)));
        when(mockDao.getRegionPopulation("Eastern Asia")).thenReturn(Optional.of(report("Eastern Asia", "Region", 1507328000L)));
        when(mockDao.getCountryPopulation("Japan")).thenReturn(Optional.of(report("Japan", "Country", 126714000L)));
        when(mockDao.getDistrictPopulation("Shanghai")).thenReturn(Optional.of(report("Shanghai", "District", 9696300L)));
        when(mockDao.getCityPopulation("Tokyo")).thenReturn(Optional.of(report("Tokyo", "City", 7980230L)));

        service.displayAll();

        String output = outContent.toString();
        assertTrue(output.contains("Total Population of the World"));
        assertTrue(output.contains("Total Population of Continent: Asia"));
        assertTrue(output.contains("Total Population of Region: Eastern Asia"));
        assertTrue(output.contains("Total Population of Country: Japan"));
        assertTrue(output.contains("Total Population of District: Shanghai"));
        assertTrue(output.contains("Total Population of City: Tokyo"));
        assertTrue(output.contains("World"));
        assertTrue(output.contains("Asia"));
        assertTrue(output.contains("Eastern Asia"));
        assertTrue(output.contains("Japan"));
        assertTrue(output.contains("Shanghai"));
        assertTrue(output.contains("Tokyo"));

        verify(mockDao).getWorldPopulation();
        verify(mockDao).getContinentPopulation("Asia");
        verify(mockDao).getRegionPopulation("Eastern Asia");
        verify(mockDao).getCountryPopulation("Japan");
        verify(mockDao).getDistrictPopulation("Shanghai");
        verify(mockDao).getCityPopulation("Tokyo");
    }

    @Test
    void testDisplayHandlesEmptyOptional() {
        when(mockDao.getCityPopulation("Unknown")).thenReturn(Optional.empty());
        service.displayCityPopulation("Unknown");

        String output = outContent.toString();
        assertTrue(output.contains("Total Population of City: Unknown"));
        verify(mockDao).getCityPopulation("Unknown");
    }
}
