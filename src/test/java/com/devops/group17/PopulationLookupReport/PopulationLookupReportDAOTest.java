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
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("PopulationLookupReportDAO Unit Tests")
class PopulationLookupReportDAOTest {

    @Mock
    private Connection mockConnection;

    @Mock
    private PreparedStatement mockStatement;

    @Mock
    private ResultSet mockResultSet;

    private void stubPopulationResult(long population) throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockStatement);
        when(mockStatement.executeQuery()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(true);
        when(mockResultSet.getObject("TotalPopulation")).thenReturn(population);
        when(mockResultSet.getLong("TotalPopulation")).thenReturn(population);
    }

    @Test
    void testGetWorldPopulation() throws SQLException {
        stubPopulationResult(6078749450L);
        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);

        Optional<PopulationLookupReport> result = dao.getWorldPopulation();
        assertTrue(result.isPresent());
        assertEquals("World", result.get().getName());
        assertEquals("World", result.get().getEntityType());
        assertEquals(6078749450L, result.get().getPopulation());
    }

    @Test
    void testGetContinentPopulation() throws SQLException {
        stubPopulationResult(3705025700L);
        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);

        Optional<PopulationLookupReport> result = dao.getContinentPopulation(" Asia ");
        assertTrue(result.isPresent());
        assertEquals("Asia", result.get().getName());
        assertEquals("Continent", result.get().getEntityType());
        assertEquals(3705025700L, result.get().getPopulation());
        verify(mockStatement).setString(1, "Asia");
    }

    @Test
    void testGetRegionPopulation() throws SQLException {
        stubPopulationResult(1507328000L);
        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);

        Optional<PopulationLookupReport> result = dao.getRegionPopulation("Eastern Asia");
        assertTrue(result.isPresent());
        assertEquals("Eastern Asia", result.get().getName());
        assertEquals("Region", result.get().getEntityType());
        assertEquals(1507328000L, result.get().getPopulation());
        verify(mockStatement).setString(1, "Eastern Asia");
    }

    @Test
    void testGetCountryPopulation() throws SQLException {
        stubPopulationResult(126714000L);
        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);

        Optional<PopulationLookupReport> result = dao.getCountryPopulation("Japan");
        assertTrue(result.isPresent());
        assertEquals("Japan", result.get().getName());
        assertEquals("Country", result.get().getEntityType());
        assertEquals(126714000L, result.get().getPopulation());
        verify(mockStatement).setString(1, "Japan");
    }

    @Test
    void testGetDistrictPopulation() throws SQLException {
        stubPopulationResult(9696300L);
        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);

        Optional<PopulationLookupReport> result = dao.getDistrictPopulation("Shanghai");
        assertTrue(result.isPresent());
        assertEquals("Shanghai", result.get().getName());
        assertEquals("District", result.get().getEntityType());
        assertEquals(9696300L, result.get().getPopulation());
        verify(mockStatement).setString(1, "Shanghai");
    }

    @Test
    void testGetCityPopulation() throws SQLException {
        stubPopulationResult(7980230L);
        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);

        Optional<PopulationLookupReport> result = dao.getCityPopulation("Tokyo");
        assertTrue(result.isPresent());
        assertEquals("Tokyo", result.get().getName());
        assertEquals("City", result.get().getEntityType());
        assertEquals(7980230L, result.get().getPopulation());
        verify(mockStatement).setString(1, "Tokyo");
    }

    @Test
    void testBlankInputsReturnEmpty() {
        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);

        assertTrue(dao.getContinentPopulation(" ").isEmpty());
        assertTrue(dao.getContinentPopulation(null).isEmpty());
        assertTrue(dao.getRegionPopulation(" ").isEmpty());
        assertTrue(dao.getRegionPopulation(null).isEmpty());
        assertTrue(dao.getCountryPopulation("").isEmpty());
        assertTrue(dao.getCountryPopulation(null).isEmpty());
        assertTrue(dao.getDistrictPopulation(" ").isEmpty());
        assertTrue(dao.getDistrictPopulation(null).isEmpty());
        assertTrue(dao.getCityPopulation("").isEmpty());
        assertTrue(dao.getCityPopulation(null).isEmpty());
    }

    @Test
    void testEmptyOrNullResultSetReturnsEmpty() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockStatement);
        when(mockStatement.executeQuery()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(false);

        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);
        assertTrue(dao.getCountryPopulation("Unknown").isEmpty());

        when(mockResultSet.next()).thenReturn(true);
        when(mockResultSet.getObject("TotalPopulation")).thenReturn(null);
        assertTrue(dao.getRegionPopulation("Unknown").isEmpty());
    }

    @Test
    void testExceptionReturnsEmpty() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenThrow(new SQLException("DB error"));
        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);

        assertTrue(dao.getWorldPopulation().isEmpty());
    }
}
