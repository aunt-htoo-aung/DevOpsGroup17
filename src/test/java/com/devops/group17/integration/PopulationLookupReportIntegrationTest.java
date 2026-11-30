package com.devops.group17.integration;

import com.devops.group17.PopulationLookupReport.PopulationLookupReport;
import com.devops.group17.PopulationLookupReport.PopulationLookupReportDAO;
import com.devops.group17.PopulationLookupReport.PopulationLookupReportService;
import org.junit.jupiter.api.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.util.List;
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
    void testLookupByCityCountryContinentAndUnknown() {
        Optional<List<PopulationLookupReport>> byCity = dao.lookupPopulationByName("Tokyo");
        assertTrue(byCity.isPresent());
        assertFalse(byCity.get().isEmpty());
        assertEquals("Tokyo", byCity.get().get(0).getCity());
        assertEquals("Japan", byCity.get().get(0).getCountry());

        Optional<List<PopulationLookupReport>> byCountry = dao.lookupPopulationByName("Japan");
        assertTrue(byCountry.isPresent());
        assertFalse(byCountry.get().isEmpty());
        assertEquals("Tokyo", byCountry.get().get(0).getCity());

        Optional<List<PopulationLookupReport>> byContinent = dao.lookupPopulationByName("Europe");
        assertTrue(byContinent.isPresent());
        assertFalse(byContinent.get().isEmpty());
        assertTrue(byContinent.get().stream().allMatch(r -> "Europe".equals(r.getContinent())));

        Optional<List<PopulationLookupReport>> empty = dao.lookupPopulationByName("NonExistentPlaceXYZ");
        assertTrue(empty.isPresent());
        assertTrue(empty.get().isEmpty());
    }

    @Test
    void testServiceDisplayPopulationLookupReport() {
        service.displayPopulationLookupReport("Paris");
        String output = outContent.toString();
        assertTrue(output.contains("Paris"));
        assertTrue(output.contains("France"));
    }
}
