package com.devops.group17.integration;

import com.devops.group17.Population_Report.PopulationReport;
import com.devops.group17.Population_Report.PopulationReportDAO;
import com.devops.group17.Population_Report.PopulationReportService;
import org.junit.jupiter.api.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Population Report Integration Tests")
class PopulationReportIntegrationTest {

    private static Connection con;
    private PopulationReportDAO dao;
    private PopulationReportService service;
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
        dao = new PopulationReportDAO(con);
        service = new PopulationReportService(con);
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testGetContinentPopulationReport() {
        Optional<List<PopulationReport>> result = dao.getContinentPopulationReport();
        assertTrue(result.isPresent());
        List<PopulationReport> continents = result.get();
        assertEquals(7, continents.size());

        PopulationReport asia = continents.get(0);
        assertEquals("Asia", asia.getName());
        assertTrue(asia.getTotalPopulation() > 0);
        assertTrue(asia.getCityPopulation() > 0);
        assertEquals(asia.getTotalPopulation() - asia.getCityPopulation(), asia.getNonCityPopulation());

        PopulationReport antarctica = continents.stream()
                .filter(c -> "Antarctica".equals(c.getName()))
                .findFirst()
                .orElseThrow();
        assertEquals(0L, antarctica.getTotalPopulation());
        assertEquals(0L, antarctica.getCityPopulation());
        assertEquals(0L, antarctica.getNonCityPopulation());
    }

    @Test
    void testGetRegionAndCountryPopulationReport() {
        Optional<List<PopulationReport>> regions = dao.getRegionPopulationReport();
        assertTrue(regions.isPresent());
        assertFalse(regions.get().isEmpty());
        assertTrue(regions.get().get(0).getTotalPopulation() >= regions.get().get(1).getTotalPopulation());

        Optional<List<PopulationReport>> countries = dao.getCountryPopulationReport();
        assertTrue(countries.isPresent());
        assertEquals(239, countries.get().size());
        PopulationReport china = countries.get().get(0);
        assertEquals("China", china.getName());
        assertEquals(1277558000L, china.getTotalPopulation());
        assertTrue(china.getCityPopulation() > 0);
        assertEquals(china.getTotalPopulation() - china.getCityPopulation(), china.getNonCityPopulation());
    }

    @Test
    void testServiceDisplayContinentPopulationReport() {
        service.displayContinentPopulationReport();
        String output = outContent.toString();
        assertTrue(output.contains("Display Continent Population report"));
        assertTrue(output.contains("Asia"));
    }
}
