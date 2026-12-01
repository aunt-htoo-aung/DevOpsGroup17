package com.devops.group17.CityReport;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("CityReportService Unit Tests")
class CityReportServiceTest {

    @Mock
    private CityReportDAO mockCityReportDAO;

    @Mock
    private Connection mockConnection;

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("Constructor with Connection initializes service correctly")
    void testConstructorWithConnection() {
        CityReportService service = new CityReportService(mockConnection);
        assertNotNull(service);
    }

    @Test
    @DisplayName("[Req 7] displayCityReport prints table with correct headers and values when data is available")
    void testDisplayCityReport_Success() {
        CityReport r1 = new CityReport();
        r1.setName("Mumbai (Bombay)");
        r1.setCountry("India");
        r1.setDistrict("Maharashtra");
        r1.setPopulation(10500000L);

        CityReport r2 = new CityReport();
        r2.setName("Seoul");
        r2.setCountry("South Korea");
        r2.setDistrict("Seoul");
        r2.setPopulation(9981619L);

        List<CityReport> mockList = Arrays.asList(r1, r2);
        when(mockCityReportDAO.getCityReport()).thenReturn(Optional.of(mockList));

        CityReportService service = new CityReportService(mockCityReportDAO);
        service.displayCityReport();

        String output = outContent.toString();

        assertTrue(output.contains("All Cities in the World"));
        assertTrue(output.contains("City Name"));
        assertTrue(output.contains("Country"));
        assertTrue(output.contains("District"));
        assertTrue(output.contains("Population"));
        assertTrue(output.contains("Mumbai (Bombay)"));
        assertTrue(output.contains("India"));
        assertTrue(output.contains("Maharashtra"));
        assertTrue(output.contains("10500000"));
        assertTrue(output.contains("Seoul"));
        assertTrue(output.contains("9981619"));

        verify(mockCityReportDAO, times(1)).getCityReport();
    }

    @Test
    @DisplayName("[Req 8] displayCityReportByContinent prints table with correct headers and values when data is available")
    void testDisplayCityReportByContinent_Success() {
        CityReport r1 = new CityReport();
        r1.setName("Jakarta");
        r1.setCountry("Indonesia");
        r1.setDistrict("Jakarta Raya");
        r1.setPopulation(8761400L);

        List<CityReport> mockList = Arrays.asList(r1, r1);
        when(mockCityReportDAO.getCityReportByContinent("Asia")).thenReturn(Optional.of(mockList));

        CityReportService service = new CityReportService(mockCityReportDAO);
        service.displayCityReportByContinent("Asia");

        String output = outContent.toString();

        assertTrue(output.contains("Cities in Continent: Asia"));
        assertTrue(output.contains("Jakarta"));
        assertTrue(output.contains("Indonesia"));
        assertTrue(output.contains("Jakarta Raya"));
        assertTrue(output.contains("8761400"));

        verify(mockCityReportDAO, times(1)).getCityReportByContinent("Asia");
    }

    @Test
    @DisplayName("[Req 9] displayCityReportByRegion prints table with correct headers and values when data is available")
    void testDisplayCityReportByRegion_Success() {
        CityReport r1 = new CityReport();
        r1.setName("Bangkok");
        r1.setCountry("Thailand");
        r1.setDistrict("Bangkok");
        r1.setPopulation(6320174L);

        List<CityReport> mockList = Arrays.asList(r1, r1);
        when(mockCityReportDAO.getCityReportByRegion("Southeast Asia")).thenReturn(Optional.of(mockList));

        CityReportService service = new CityReportService(mockCityReportDAO);
        service.displayCityReportByRegion("Southeast Asia");

        String output = outContent.toString();

        assertTrue(output.contains("Cities in Region: Southeast Asia"));
        assertTrue(output.contains("Bangkok"));
        assertTrue(output.contains("Thailand"));
        assertTrue(output.contains("6320174"));

        verify(mockCityReportDAO, times(1)).getCityReportByRegion("Southeast Asia");
    }

    @Test
    @DisplayName("[Req 10] displayCityReportByCountry prints table with correct headers and values when data is available")
    void testDisplayCityReportByCountry_Success() {
        CityReport r1 = new CityReport();
        r1.setName("Bangkok");
        r1.setCountry("Thailand");
        r1.setDistrict("Bangkok");
        r1.setPopulation(6320174L);

        List<CityReport> mockList = Arrays.asList(r1, r1);
        when(mockCityReportDAO.getCityReportByCountry("Thailand")).thenReturn(Optional.of(mockList));

        CityReportService service = new CityReportService(mockCityReportDAO);
        service.displayCityReportByCountry("Thailand");

        String output = outContent.toString();

        assertTrue(output.contains("Cities in Country: Thailand"));
        assertTrue(output.contains("Bangkok"));
        assertTrue(output.contains("Thailand"));
        assertTrue(output.contains("6320174"));

        verify(mockCityReportDAO, times(1)).getCityReportByCountry("Thailand");
    }

    @Test
    @DisplayName("[Req 11] displayCityReportByDistrict prints table with correct headers and values when data is available")
    void testDisplayCityReportByDistrict_Success() {
        CityReport r1 = new CityReport();
        r1.setName("Seoul");
        r1.setCountry("South Korea");
        r1.setDistrict("Seoul");
        r1.setPopulation(9981619L);

        List<CityReport> mockList = Arrays.asList(r1, r1);
        when(mockCityReportDAO.getCityReportByDistrict("Seoul")).thenReturn(Optional.of(mockList));

        CityReportService service = new CityReportService(mockCityReportDAO);
        service.displayCityReportByDistrict("Seoul");

        String output = outContent.toString();

        assertTrue(output.contains("Cities in District: Seoul"));
        assertTrue(output.contains("Seoul"));
        assertTrue(output.contains("South Korea"));
        assertTrue(output.contains("9981619"));

        verify(mockCityReportDAO, times(1)).getCityReportByDistrict("Seoul");
    }

    @Test
    @DisplayName("[Req 12] displayTopNWorldCities prints table with correct headers and values when data is available")
    void testDisplayTopNWorldCities_Success() {
        CityReport r1 = new CityReport();
        r1.setName("Mumbai (Bombay)");
        r1.setCountry("India");
        r1.setDistrict("Maharashtra");
        r1.setPopulation(10500000L);

        List<CityReport> mockList = Arrays.asList(r1, r1);
        when(mockCityReportDAO.getTopNWorldCities(5)).thenReturn(Optional.of(mockList));

        CityReportService service = new CityReportService(mockCityReportDAO);
        service.displayTopNWorldCities(5);

        String output = outContent.toString();

        assertTrue(output.contains("Top 5 Cities in the World"));
        assertTrue(output.contains("Mumbai (Bombay)"));
        assertTrue(output.contains("India"));
        assertTrue(output.contains("10500000"));

        verify(mockCityReportDAO, times(1)).getTopNWorldCities(5);
    }

    @Test
    @DisplayName("[Req 13] displayTopNContinentCities prints table with correct headers and values when data is available")
    void testDisplayTopNContinentCities_Success() {
        CityReport r1 = new CityReport();
        r1.setName("Seoul");
        r1.setCountry("South Korea");
        r1.setDistrict("Seoul");
        r1.setPopulation(9981619L);

        List<CityReport> mockList = Arrays.asList(r1, r1);
        when(mockCityReportDAO.getTopNContinentCities("Asia", 3)).thenReturn(Optional.of(mockList));

        CityReportService service = new CityReportService(mockCityReportDAO);
        service.displayTopNContinentCities("Asia", 3);

        String output = outContent.toString();

        assertTrue(output.contains("Top 3 Cities in Continent: Asia"));
        assertTrue(output.contains("Seoul"));
        assertTrue(output.contains("South Korea"));
        assertTrue(output.contains("9981619"));

        verify(mockCityReportDAO, times(1)).getTopNContinentCities("Asia", 3);
    }

    @Test
    @DisplayName("[Req 14] displayTopNRegionCities prints table with correct headers and values when data is available")
    void testDisplayTopNRegionCities_Success() {
        CityReport r1 = new CityReport();
        r1.setName("Jakarta");
        r1.setCountry("Indonesia");
        r1.setDistrict("Jakarta Raya");
        r1.setPopulation(8761400L);

        List<CityReport> mockList = Arrays.asList(r1, r1);
        when(mockCityReportDAO.getTopNRegionCities("Southeast Asia", 3)).thenReturn(Optional.of(mockList));

        CityReportService service = new CityReportService(mockCityReportDAO);
        service.displayTopNRegionCities("Southeast Asia", 3);

        String output = outContent.toString();

        assertTrue(output.contains("Top 3 Cities in Region: Southeast Asia"));
        assertTrue(output.contains("Jakarta"));
        assertTrue(output.contains("Indonesia"));
        assertTrue(output.contains("8761400"));

        verify(mockCityReportDAO, times(1)).getTopNRegionCities("Southeast Asia", 3);
    }

    @Test
    @DisplayName("[Req 15] displayTopNCountryCities prints table with correct headers and values when data is available")
    void testDisplayTopNCountryCities_Success() {
        CityReport r1 = new CityReport();
        r1.setName("Bangkok");
        r1.setCountry("Thailand");
        r1.setDistrict("Bangkok");
        r1.setPopulation(6320174L);

        List<CityReport> mockList = Arrays.asList(r1, r1);
        when(mockCityReportDAO.getTopNCountryCities("Thailand", 2)).thenReturn(Optional.of(mockList));

        CityReportService service = new CityReportService(mockCityReportDAO);
        service.displayTopNCountryCities("Thailand", 2);

        String output = outContent.toString();

        assertTrue(output.contains("Top 2 Cities in Country: Thailand"));
        assertTrue(output.contains("Bangkok"));
        assertTrue(output.contains("Thailand"));
        assertTrue(output.contains("6320174"));

        verify(mockCityReportDAO, times(1)).getTopNCountryCities("Thailand", 2);
    }

    @Test
    @DisplayName("[Req 16] displayTopNDistrictCities prints table with correct headers and values when data is available")
    void testDisplayTopNDistrictCities_Success() {
        CityReport r1 = new CityReport();
        r1.setName("Bangkok");
        r1.setCountry("Thailand");
        r1.setDistrict("Bangkok");
        r1.setPopulation(6320174L);

        List<CityReport> mockList = Arrays.asList(r1, r1);
        when(mockCityReportDAO.getTopNDistrictCities("Bangkok", 1)).thenReturn(Optional.of(mockList));

        CityReportService service = new CityReportService(mockCityReportDAO);
        service.displayTopNDistrictCities("Bangkok", 1);

        String output = outContent.toString();

        assertTrue(output.contains("Top 1 Cities in District: Bangkok"));
        assertTrue(output.contains("Bangkok"));
        assertTrue(output.contains("Thailand"));
        assertTrue(output.contains("6320174"));

        verify(mockCityReportDAO, times(1)).getTopNDistrictCities("Bangkok", 1);
    }

    @Test
    @DisplayName("displayAll prints titles for all City Reports (Req 7 - 16)")
    void testDisplayAll() {
        CityReport r1 = new CityReport();
        r1.setName("Tokyo");
        r1.setCountry("Japan");
        r1.setDistrict("Tokyo-to");
        r1.setPopulation(7980230L);
        List<CityReport> mockList = List.of(r1);

        when(mockCityReportDAO.getCityReport()).thenReturn(Optional.of(mockList));
        when(mockCityReportDAO.getCityReportByContinent("Asia")).thenReturn(Optional.of(mockList));
        when(mockCityReportDAO.getCityReportByRegion("Western Europe")).thenReturn(Optional.of(mockList));
        when(mockCityReportDAO.getCityReportByCountry("Japan")).thenReturn(Optional.of(mockList));
        when(mockCityReportDAO.getCityReportByDistrict("Shanghai")).thenReturn(Optional.of(mockList));
        when(mockCityReportDAO.getTopNWorldCities(10)).thenReturn(Optional.of(mockList));
        when(mockCityReportDAO.getTopNContinentCities("Asia", 5)).thenReturn(Optional.of(mockList));
        when(mockCityReportDAO.getTopNRegionCities("Western Europe", 5)).thenReturn(Optional.of(mockList));
        when(mockCityReportDAO.getTopNCountryCities("Japan", 5)).thenReturn(Optional.of(mockList));
        when(mockCityReportDAO.getTopNDistrictCities("Tokyo-to", 5)).thenReturn(Optional.of(mockList));

        new CityReportService(mockCityReportDAO).displayAll();

        String output = outContent.toString();
        assertTrue(output.contains("--- All Cities in the World ---"));
        assertTrue(output.contains("--- Cities in Continent: Asia ---"));
        assertTrue(output.contains("--- Cities in Region: Western Europe ---"));
        assertTrue(output.contains("--- Cities in Country: Japan ---"));
        assertTrue(output.contains("--- Cities in District: Shanghai ---"));
        assertTrue(output.contains("--- Top 10 Cities in the World ---"));
        assertTrue(output.contains("--- Top 5 Cities in Continent: Asia ---"));
        assertTrue(output.contains("--- Top 5 Cities in Region: Western Europe ---"));
        assertTrue(output.contains("--- Top 5 Cities in Country: Japan ---"));
        assertTrue(output.contains("--- Top 5 Cities in District: Tokyo-to ---"));
    }

}