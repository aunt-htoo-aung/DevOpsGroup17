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

    @Test
    void testDisplayAllSpecificLookups() {
        PopulationLookupReport world = new PopulationLookupReport();
        world.setName("World");
        world.setEntityType("World");
        world.setPopulation(6078749450L);

        when(mockDao.getWorldPopulation()).thenReturn(Optional.of(world));
        when(mockDao.getContinentPopulation("Asia")).thenReturn(Optional.empty());
        when(mockDao.getRegionPopulation("Eastern Asia")).thenReturn(Optional.empty());
        when(mockDao.getCountryPopulation("Japan")).thenReturn(Optional.empty());
        when(mockDao.getDistrictPopulation("Shanghai")).thenReturn(Optional.empty());
        when(mockDao.getCityPopulation("Tokyo")).thenReturn(Optional.empty());

        service.displayWorldPopulation();
        service.displayContinentPopulation("Asia");
        service.displayRegionPopulation("Eastern Asia");
        service.displayCountryPopulation("Japan");
        service.displayDistrictPopulation("Shanghai");
        service.displayCityPopulation("Tokyo");

        String output = outContent.toString();
        assertTrue(output.contains("World"));
        assertTrue(output.contains("6078749450"));

        verify(mockDao).getWorldPopulation();
        verify(mockDao).getContinentPopulation("Asia");
        verify(mockDao).getRegionPopulation("Eastern Asia");
        verify(mockDao).getCountryPopulation("Japan");
        verify(mockDao).getDistrictPopulation("Shanghai");
        verify(mockDao).getCityPopulation("Tokyo");
    }
}
