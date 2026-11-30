package com.devops.group17.integration;

import com.devops.group17.Capital_City_Report.CapitalCityReport;
import com.devops.group17.Capital_City_Report.CapitalCityReportDAO;
import com.devops.group17.Capital_City_Report.CapitalCityReportService;
import org.junit.jupiter.api.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Capital City Report Integration Tests")
class CapitalCityReportIntegrationTest {

    private static Connection con;
    private CapitalCityReportDAO dao;
    private CapitalCityReportService service;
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
        dao = new CapitalCityReportDAO(con);
        service = new CapitalCityReportService(con);
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testWorldContinentAndRegionCapitals() {
        Optional<List<CapitalCityReport>> world = dao.getWorldCapitalCities();
        assertTrue(world.isPresent());
        assertEquals(232, world.get().size());
        assertEquals("Seoul", world.get().get(0).getName());

        Optional<List<CapitalCityReport>> asia = dao.getContinentCapitalCities("Asia");
        assertTrue(asia.isPresent());
        assertFalse(asia.get().isEmpty());
        assertEquals("Seoul", asia.get().get(0).getName());

        Optional<List<CapitalCityReport>> westernEurope = dao.getRegionCapitalCities("Western Europe");
        assertTrue(westernEurope.isPresent());
        assertFalse(westernEurope.get().isEmpty());
        assertTrue(westernEurope.get().stream().anyMatch(c -> "Paris".equals(c.getName())));
    }

    @Test
    void testTopNCapitalCities() {
        Optional<List<CapitalCityReport>> top2World = dao.getTopNWorldCapitalCities(2);
        assertTrue(top2World.isPresent());
        assertEquals(2, top2World.get().size());
        assertEquals("Seoul", top2World.get().get(0).getName());

        Optional<List<CapitalCityReport>> top1Asia = dao.getTopNContinentCapitalCities("Asia", 1);
        assertTrue(top1Asia.isPresent());
        assertEquals("Seoul", top1Asia.get().get(0).getName());

        Optional<List<CapitalCityReport>> top1EasternAsia = dao.getTopNRegionCapitalCities("Eastern Asia", 1);
        assertTrue(top1EasternAsia.isPresent());
        assertEquals("Seoul", top1EasternAsia.get().get(0).getName());
    }

    @Test
    void testServiceDisplayTopNWorldCapitalCities() {
        service.displayTopNWorldCapitalCities(5);
        String output = outContent.toString();
        assertTrue(output.contains("Seoul"));
        // Non-capital cities should not appear
        assertFalse(output.contains("Mumbai (Bombay)"));
    }
}
