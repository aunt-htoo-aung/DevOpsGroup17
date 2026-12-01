package com.devops.group17.integration;

import com.devops.group17.PopulationLookupReport.PopulationLookupReport;
import com.devops.group17.PopulationLookupReport.PopulationLookupReportDAO;
import com.devops.group17.PopulationLookupReport.PopulationLookupReportService;
import org.junit.jupiter.api.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Population Lookup Report Integration Tests")
class PopulationLookupReportIntegrationTest {

    private static Connection con;
    private PopulationLookupReportDAO dao;
    private PopulationLookupReportService service;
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
        dao = new PopulationLookupReportDAO(con);
        service = new PopulationLookupReportService(con);
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testReq26To31_SpecificPopulationLookups() {
        Optional<PopulationLookupReport> world = dao.getWorldPopulation();
        assertTrue(world.isPresent());
        assertEquals("World", world.get().getName());
        assertEquals("World", world.get().getEntityType());
        assertEquals(6078749450L, world.get().getPopulation());

        Optional<PopulationLookupReport> asia = dao.getContinentPopulation("Asia");
        assertTrue(asia.isPresent());
        assertEquals("Continent", asia.get().getEntityType());
        assertTrue(asia.get().getPopulation() > 3_000_000_000L);

        Optional<PopulationLookupReport> easternAsia = dao.getRegionPopulation("Eastern Asia");
        assertTrue(easternAsia.isPresent());
        assertEquals("Region", easternAsia.get().getEntityType());
        assertTrue(easternAsia.get().getPopulation() > 1_000_000_000L);

        Optional<PopulationLookupReport> japan = dao.getCountryPopulation("Japan");
        assertTrue(japan.isPresent());
        assertEquals("Country", japan.get().getEntityType());
        assertEquals(126714000L, japan.get().getPopulation());

        Optional<PopulationLookupReport> shanghai = dao.getDistrictPopulation("Shanghai");
        assertTrue(shanghai.isPresent());
        assertEquals("District", shanghai.get().getEntityType());
        assertEquals(9696300L, shanghai.get().getPopulation());

        Optional<PopulationLookupReport> tokyo = dao.getCityPopulation("Tokyo");
        assertTrue(tokyo.isPresent());
        assertEquals("City", tokyo.get().getEntityType());
        assertEquals(7980230L, tokyo.get().getPopulation());

        assertTrue(dao.getCountryPopulation("NonExistentCountryXYZ").isEmpty());
    }

    @Test
    void testServiceDisplayMethods() {
        service.displayWorldPopulation();
        service.displayContinentPopulation("Asia");
        service.displayRegionPopulation("Eastern Asia");
        service.displayCountryPopulation("Japan");
        service.displayDistrictPopulation("Shanghai");
        service.displayCityPopulation("Tokyo");

        String output = outContent.toString();
        assertTrue(output.contains("World"));
        assertTrue(output.contains("Asia"));
        assertTrue(output.contains("Japan"));
        assertTrue(output.contains("Tokyo"));
    }
}
