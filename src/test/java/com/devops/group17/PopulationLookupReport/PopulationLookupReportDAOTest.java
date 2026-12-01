package com.devops.group17.PopulationLookupReport;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("PopulationLookupReportDAO Unit Test")
class PopulationLookupReportDAOTest {

    @Mock
    private Connection mockConnection;

    @Mock
    private PreparedStatement mockPreparedStatement;

    @Mock
    private ResultSet mockResultSet;

    @Test
    @DisplayName("Retrieves and maps population lookup records by the search term")
    void testLookupPopulationByName_Success() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true, false);
        when(mockResultSet.getString("CityName")).thenReturn("Kingstown");
        when(mockResultSet.getString("CountryName")).thenReturn("Saint Vincent and the Grenadines");
        when(mockResultSet.getString("District")).thenReturn("St George");
        when(mockResultSet.getString("CountryCode")).thenReturn("VCT");
        when(mockResultSet.getLong("Population")).thenReturn(17100L);
        when(mockResultSet.getString("Continent")).thenReturn("North America");
        when(mockResultSet.getString("Region")).thenReturn("Caribbean");

        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);
        Optional<List<PopulationLookupReport>> result = dao.lookupPopulationByName("Kingstown");

        assertTrue(result.isPresent());
        List<PopulationLookupReport> reports = result.get();
        assertEquals(1, reports.size());

        PopulationLookupReport report = reports.get(0);
        assertEquals("Kingstown", report.getName());
        assertEquals("Kingstown", report.getCity());
        assertEquals("Saint Vincent and the Grenadines", report.getCountry());
        assertEquals("St George", report.getDistrict());
        assertEquals("VCT", report.getCountryCode());
        assertEquals(17100L, report.getPopulation());
        assertEquals("North America", report.getContinent());
        assertEquals("Caribbean", report.getRegion());

        verify(mockPreparedStatement, times(1)).setString(1, "%Kingstown%");
        verify(mockPreparedStatement, times(1)).setString(2, "%Kingstown%");
        verify(mockPreparedStatement, times(1)).setString(3, "%Kingstown%");
        verify(mockPreparedStatement, times(1)).setString(4, "%Kingstown%");
        verify(mockPreparedStatement, times(1)).executeQuery();
    }

    @Test
    @DisplayName("Returns an empty list inside Optional when there is no matching records")
    void testLookupPopulationByName_NoResults() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(false);

        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);
        Optional<List<PopulationLookupReport>> result = dao.lookupPopulationByName("UnknownPlace");

        assertTrue(result.isPresent());
        assertTrue(result.get().isEmpty());
    }

    @Test
    @DisplayName("Returns Optional.empty() when there is a SQLException occurs")
    void testLookupPopulationByName_DatabaseError() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenThrow(new SQLException("Database connection failed"));

        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);
        Optional<List<PopulationLookupReport>> result = dao.lookupPopulationByName("Asia");

        assertTrue(result.isEmpty());
    }
}
