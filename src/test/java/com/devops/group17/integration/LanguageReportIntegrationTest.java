package com.devops.group17.integration;

import com.devops.group17.LanguageReport.LanguageReport;
import com.devops.group17.LanguageReport.LanguageReportDAO;
import com.devops.group17.LanguageReport.LanguageReportService;
import org.junit.jupiter.api.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Language Report Integration Tests")
class LanguageReportIntegrationTest {

    private static Connection con;
    private LanguageReportDAO dao;
    private LanguageReportService service;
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
        dao = new LanguageReportDAO(con);
        service = new LanguageReportService(con);
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testGetLanguageReport_ReturnsTargetLanguagesOrderedBySpeakersDesc() {
        Optional<List<LanguageReport>> result = dao.getLanguageReport();
        assertTrue(result.isPresent());
        List<LanguageReport> languages = result.get();

        assertEquals(5, languages.size());
        assertEquals("Chinese", languages.get(0).getLanguage());

        for (int i = 0; i < languages.size() - 1; i++) {
            assertTrue(languages.get(i).getTotalSpeakers() >= languages.get(i + 1).getTotalSpeakers());
            assertTrue(languages.get(i).getWorldPercentage() > 0.0);
        }
    }

    @Test
    void testServiceDisplayLanguageReport() {
        service.displayLanguageReport();
        String output = outContent.toString();
        assertTrue(output.contains("Chinese"));
        assertTrue(output.contains("English"));
        assertTrue(output.contains("Hindi"));
        assertTrue(output.contains("Spanish"));
        assertTrue(output.contains("Arabic"));
        assertFalse(output.contains("Japanese"));
    }
}
