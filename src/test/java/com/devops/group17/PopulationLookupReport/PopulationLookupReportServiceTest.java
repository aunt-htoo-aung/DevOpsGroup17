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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("PopulationLookupReportService Unit Tests")
class PopulationLookupReportServiceTest {

    @Mock
    private Connection mockConnection;

    @Mock
    private PreparedStatement mockPreparedStatement;

    @Mock
    private ResultSet mockResultSet;

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outputStreamCaptor;

    @BeforeEach
    void setUp() {
        outputStreamCaptor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("Displays population lookup table when records are found")
    void testDisplayPopulationLookupReport_Success() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true, false);
        when(mockResultSet.getString("CityName")).thenReturn("Chicago");
        when(mockResultSet.getString("CountryName")).thenReturn("United States");
        when(mockResultSet.getString("District")).thenReturn("Illinois");
        when(mockResultSet.getString("CountryCode")).thenReturn("USA");
        when(mockResultSet.getLong("Population")).thenReturn(2896016L);
        when(mockResultSet.getString("Continent")).thenReturn("North America");
        when(mockResultSet.getString("Region")).thenReturn("North America");

        PopulationLookupReportService service = new PopulationLookupReportService(mockConnection);
        service.displayPopulationLookupReport("Chicago");

        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Displaying population lookup report for keyword: 'Chicago'"));
        assertTrue(output.contains("Chicago"));
        assertTrue(output.contains("Illinois"));
        assertTrue(output.contains("United States"));
        assertTrue(output.contains("USA"));
        assertTrue(output.contains("2896016"));
    }

    @Test
    @DisplayName("Handles empty results gracefully without throwing exceptions")
    void testDisplayPopulationLookupReport_NoResults() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(false);

        PopulationLookupReportService service = new PopulationLookupReportService(mockConnection);
        assertDoesNotThrow(() -> service.displayPopulationLookupReport("NonExistentCity"));

        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Displaying population lookup report for keyword: 'NonExistentCity'"));
    }

    @Test
    @DisplayName("Handles database failure without throwing exceptions")
    void testDisplayPopulationLookupReport_DatabaseError() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenThrow(new SQLException("Connection lost"));

        PopulationLookupReportService service = new PopulationLookupReportService(mockConnection);
        assertDoesNotThrow(() -> service.displayPopulationLookupReport("Chicago"));

        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Displaying population lookup report for keyword: 'Chicago'"));
        assertTrue(output.contains("Failed to execute population lookup query"));
    }
}
