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

    @Test
    void testWorldAndEntityLookups_ReturnExpectedReport() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockStatement);
        when(mockStatement.executeQuery()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(true);
        when(mockResultSet.getObject("TotalPopulation")).thenReturn(126714000L);
        when(mockResultSet.getLong("TotalPopulation")).thenReturn(126714000L);

        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);

        Optional<PopulationLookupReport> country = dao.getCountryPopulation("Japan");
        assertTrue(country.isPresent());
        assertEquals("Japan", country.get().getName());
        assertEquals("Country", country.get().getEntityType());
        assertEquals(126714000L, country.get().getPopulation());
    }

    @Test
    void testBlankInputsReturnEmpty() {
        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);

        assertTrue(dao.getContinentPopulation(" ").isEmpty());
        assertTrue(dao.getRegionPopulation(null).isEmpty());
        assertTrue(dao.getCountryPopulation("").isEmpty());
        assertTrue(dao.getDistrictPopulation(" ").isEmpty());
        assertTrue(dao.getCityPopulation(null).isEmpty());
    }

    @Test
    void testExceptionReturnsEmpty() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenThrow(new SQLException("DB error"));
        PopulationLookupReportDAO dao = new PopulationLookupReportDAO(mockConnection);

        assertTrue(dao.getWorldPopulation().isEmpty());
    }
}
