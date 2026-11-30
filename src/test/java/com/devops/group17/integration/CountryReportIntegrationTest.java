package com.devops.group17.integration;

import com.devops.group17.CountryReport.CountryReport;
import com.devops.group17.CountryReport.CountryReportDAO;
import com.devops.group17.CountryReport.CountryReportService;
import org.junit.jupiter.api.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Country Report Integration Tests")
class CountryReportIntegrationTest {

    private static Connection con;
    private CountryReportDAO dao;
    private CountryReportService service;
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
        dao = new CountryReportDAO(con);
        service = new CountryReportService(con);
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testGetCountryReport_AllOrderedByPopulationDesc() {
        Optional<List<CountryReport>> result = dao.getCountryReport();
        assertTrue(result.isPresent());
        List<CountryReport> countries = result.get();
        assertEquals(239, countries.size());
        assertEquals("China", countries.get(0).getName());
        assertEquals("Peking", countries.get(0).getCapital());
        assertEquals("India", countries.get(1).getName());

        boolean hasAntarcticaWithNaCapital = countries.stream()
                .anyMatch(c -> "Antarctica".equals(c.getName()) && "N/A".equals(c.getCapital()));
        assertTrue(hasAntarcticaWithNaCapital);
    }

    @Test
    void testGetCountriesByContinentAndRegion() {
        Optional<List<CountryReport>> asia = dao.getCountriesByContinent("Asia");
        assertTrue(asia.isPresent());
        assertFalse(asia.get().isEmpty());
        assertEquals("China", asia.get().get(0).getName());
        assertTrue(asia.get().stream().allMatch(c -> "Asia".equals(c.getContinent())));

        Optional<List<CountryReport>> easternAsia = dao.getCountriesByRegion("Eastern Asia");
        assertTrue(easternAsia.isPresent());
        assertFalse(easternAsia.get().isEmpty());
        assertEquals("China", easternAsia.get().get(0).getName());
        assertTrue(easternAsia.get().stream().allMatch(c -> "Eastern Asia".equals(c.getRegion())));
    }

    @Test
    void testTopNCountryQueries() {
        Optional<List<CountryReport>> top2World = dao.getTopNWorldCountries(2);
        assertTrue(top2World.isPresent());
        assertEquals(2, top2World.get().size());
        assertEquals("China", top2World.get().get(0).getName());
        assertEquals("India", top2World.get().get(1).getName());

        Optional<List<CountryReport>> top1Asia = dao.getTopNContinentCountries("Asia", 1);
        assertTrue(top1Asia.isPresent());
        assertEquals(1, top1Asia.get().size());
        assertEquals("China", top1Asia.get().get(0).getName());

        Optional<List<CountryReport>> top1EasternAsia = dao.getTopNRegionCountries("Eastern Asia", 1);
        assertTrue(top1EasternAsia.isPresent());
        assertEquals(1, top1EasternAsia.get().size());
        assertEquals("China", top1EasternAsia.get().get(0).getName());
    }

    @Test
    void testServiceDisplayCountryReport() {
        service.displayTopNWorldCountries(3);
        String output = outContent.toString();
        assertTrue(output.contains("China"));
        assertTrue(output.contains("India"));
    }
}
