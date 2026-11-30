package com.devops.group17.integration;

import com.devops.group17.CityReport.CityReport;
import com.devops.group17.CityReport.CityReportDAO;
import com.devops.group17.CityReport.CityReportService;
import org.junit.jupiter.api.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("City Report Integration Tests")
class CityReportIntegrationTest {

    private static Connection con;
    private CityReportDAO dao;
    private CityReportService service;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeAll
    static void connect() {
        con = com.devops.group17.Connection.getConnection("localhost:33060", 10000);
        assertNotNull(con, "Database connection must be established");
    }

    @AfterAll
    static void disconnect() throws Exception {
        if (con != null) {
            con.close();
        }
    }

    @BeforeEach
    void setUp() {
        dao = new CityReportDAO(con);
        service = new CityReportService(con);
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testGetCityReport_AllAndFiltered() {
        Optional<List<CityReport>> all = dao.getCityReport();
        assertTrue(all.isPresent());
        assertEquals(4079, all.get().size());
        assertEquals("Mumbai (Bombay)", all.get().get(0).getName());

        Optional<List<CityReport>> asia = dao.getCityReportByContinent("Asia");
        assertTrue(asia.isPresent());
        assertFalse(asia.get().isEmpty());
        assertEquals("Mumbai (Bombay)", asia.get().get(0).getName());

        Optional<List<CityReport>> westernEurope = dao.getCityReportByRegion("Western Europe");
        assertTrue(westernEurope.isPresent());
        assertFalse(westernEurope.get().isEmpty());

        Optional<List<CityReport>> japan = dao.getCityReportByCountry("Japan");
        assertTrue(japan.isPresent());
        assertFalse(japan.get().isEmpty());
        assertEquals("Tokyo", japan.get().get(0).getName());

        Optional<List<CityReport>> district = dao.getCityReportByDistrict("Shanghai");
        assertTrue(district.isPresent());
        assertFalse(district.get().isEmpty());
        assertEquals("Shanghai", district.get().get(0).getName());
    }

    @Test
    void testTopNCityQueries() {
        Optional<List<CityReport>> top3World = dao.getTopNWorldCities(3);
        assertTrue(top3World.isPresent());
        assertEquals(3, top3World.get().size());
        assertEquals("Mumbai (Bombay)", top3World.get().get(0).getName());
        assertEquals("Seoul", top3World.get().get(1).getName());

        Optional<List<CityReport>> top2Asia = dao.getTopNContinentCities("Asia", 2);
        assertTrue(top2Asia.isPresent());
        assertEquals(2, top2Asia.get().size());

        Optional<List<CityReport>> top1EasternAsia = dao.getTopNRegionCities("Eastern Asia", 1);
        assertTrue(top1EasternAsia.isPresent());
        assertEquals("Seoul", top1EasternAsia.get().get(0).getName());

        Optional<List<CityReport>> top2Japan = dao.getTopNCountryCities("Japan", 2);
        assertTrue(top2Japan.isPresent());
        assertEquals(2, top2Japan.get().size());
        assertEquals("Tokyo", top2Japan.get().get(0).getName());

        Optional<List<CityReport>> top1District = dao.getTopNDistrictCities("Shanghai", 1);
        assertTrue(top1District.isPresent());
        assertEquals(1, top1District.get().size());
        assertEquals("Shanghai", top1District.get().get(0).getName());
    }

    @Test
    void testServiceDisplayTopNWorldCities() {
        service.displayTopNWorldCities(3);
        String output = outContent.toString();
        assertTrue(output.contains("Mumbai (Bombay)"));
        assertTrue(output.contains("Seoul"));
    }
}
