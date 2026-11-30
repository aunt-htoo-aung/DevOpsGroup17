package com.devops.group17.CityReport;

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
@DisplayName("CityReportDAO Unit Tests")
class CityReportDAOTest {

    @Mock
    private Connection mockConnection;

    @Mock
    private PreparedStatement mockPreparedStatement;

    @Mock
    private ResultSet mockResultSet;

    @Test
    @DisplayName("[Req 7] Successfully retrieves and maps city report records")
    void testGetCityReport_Success() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true, true, false);
        when(mockResultSet.getString("City")).thenReturn("Mumbai (Bombay)", "Seoul");
        when(mockResultSet.getString("Country")).thenReturn("India", "South Korea");
        when(mockResultSet.getString("District")).thenReturn("Maharashtra", "Seoul");
        when(mockResultSet.getLong("Population")).thenReturn(10500000L, 9981619L);

        CityReportDAO dao = new CityReportDAO(mockConnection);
        Optional<List<CityReport>> result = dao.getCityReport();

        assertTrue(result.isPresent());
        List<CityReport> reports = result.get();
        assertEquals(2, reports.size());

        CityReport r1 = reports.get(0);
        assertEquals("Mumbai (Bombay)", r1.getName());
        assertEquals("India", r1.getCountry());
        assertEquals("Maharashtra", r1.getDistrict());
        assertEquals(10500000L, r1.getPopulation());

        CityReport r2 = reports.get(1);
        assertEquals("Seoul", r2.getName());
        assertEquals("South Korea", r2.getCountry());
        assertEquals("Seoul", r2.getDistrict());
        assertEquals(9981619L, r2.getPopulation());

        verify(mockConnection, times(1)).prepareStatement(anyString());
        verify(mockPreparedStatement, times(1)).executeQuery();
        verify(mockResultSet, times(3)).next();
    }

    @Test
    @DisplayName("[Req 8] Successfully retrieves and maps cities in a continent")
    void testGetCityReportByContinent_Success() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true, false);
        when(mockResultSet.getString("City")).thenReturn("Jakarta");
        when(mockResultSet.getString("Country")).thenReturn("Indonesia");
        when(mockResultSet.getString("District")).thenReturn("Jakarta Raya");
        when(mockResultSet.getLong("Population")).thenReturn(8761400L);

        CityReportDAO dao = new CityReportDAO(mockConnection);
        Optional<List<CityReport>> result = dao.getCityReportByContinent("Asia");

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals("Jakarta", result.get().get(0).getName());

        verify(mockPreparedStatement, times(1)).setObject(1, "Asia");
        verify(mockPreparedStatement, times(1)).executeQuery();
    }

    @Test
    @DisplayName("[Req 9] Successfully retrieves and maps cities in a region")
    void testGetCityReportByRegion_Success() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true, false);
        when(mockResultSet.getString("City")).thenReturn("Bangkok");
        when(mockResultSet.getString("Country")).thenReturn("Thailand");
        when(mockResultSet.getString("District")).thenReturn("Bangkok");
        when(mockResultSet.getLong("Population")).thenReturn(6320174L);

        CityReportDAO dao = new CityReportDAO(mockConnection);
        Optional<List<CityReport>> result = dao.getCityReportByRegion("Southeast Asia");

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals("Bangkok", result.get().get(0).getName());

        verify(mockPreparedStatement, times(1)).setObject(1, "Southeast Asia");
        verify(mockPreparedStatement, times(1)).executeQuery();
    }

    @Test
    @DisplayName("[Req 10] Successfully retrieves and maps cities in a country")
    void testGetCityReportByCountry_Success() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true, false);
        when(mockResultSet.getString("City")).thenReturn("Bangkok");
        when(mockResultSet.getString("Country")).thenReturn("Thailand");
        when(mockResultSet.getString("District")).thenReturn("Bangkok");
        when(mockResultSet.getLong("Population")).thenReturn(6320174L);

        CityReportDAO dao = new CityReportDAO(mockConnection);
        Optional<List<CityReport>> result = dao.getCityReportByCountry("Thailand");

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals("Thailand", result.get().get(0).getCountry());

        verify(mockPreparedStatement, times(1)).setObject(1, "Thailand");
        verify(mockPreparedStatement, times(1)).executeQuery();
    }

    @Test
    @DisplayName("[Req 11] Successfully retrieves and maps cities in a district")
    void testGetCityReportByDistrict_Success() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true, false);
        when(mockResultSet.getString("City")).thenReturn("Seoul");
        when(mockResultSet.getString("Country")).thenReturn("South Korea");
        when(mockResultSet.getString("District")).thenReturn("Seoul");
        when(mockResultSet.getLong("Population")).thenReturn(9981619L);

        CityReportDAO dao = new CityReportDAO(mockConnection);
        Optional<List<CityReport>> result = dao.getCityReportByDistrict("Seoul");

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals("Seoul", result.get().get(0).getDistrict());

        verify(mockPreparedStatement, times(1)).setObject(1, "Seoul");
        verify(mockPreparedStatement, times(1)).executeQuery();
    }

    @Test
    @DisplayName("[Req 12] Successfully retrieves top N cities in the world")
    void testGetTopNWorldCities_Success() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true, false);
        when(mockResultSet.getString("City")).thenReturn("Mumbai (Bombay)");
        when(mockResultSet.getString("Country")).thenReturn("India");
        when(mockResultSet.getString("District")).thenReturn("Maharashtra");
        when(mockResultSet.getLong("Population")).thenReturn(10500000L);

        CityReportDAO dao = new CityReportDAO(mockConnection);
        Optional<List<CityReport>> result = dao.getTopNWorldCities(5);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals("Mumbai (Bombay)", result.get().get(0).getName());

        verify(mockPreparedStatement, times(1)).setObject(1, 5);
        verify(mockPreparedStatement, times(1)).executeQuery();
    }

    @Test
    @DisplayName("[Req 13] Successfully retrieves top N cities in a continent")
    void testGetTopNContinentCities_Success() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true, false);
        when(mockResultSet.getString("City")).thenReturn("Seoul");
        when(mockResultSet.getString("Country")).thenReturn("South Korea");
        when(mockResultSet.getString("District")).thenReturn("Seoul");
        when(mockResultSet.getLong("Population")).thenReturn(9981619L);

        CityReportDAO dao = new CityReportDAO(mockConnection);
        Optional<List<CityReport>> result = dao.getTopNContinentCities("Asia", 3);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals("Seoul", result.get().get(0).getName());

        verify(mockPreparedStatement, times(1)).setObject(1, "Asia");
        verify(mockPreparedStatement, times(1)).setObject(2, 3);
        verify(mockPreparedStatement, times(1)).executeQuery();
    }

    @Test
    @DisplayName("[Req 14] Successfully retrieves top N cities in a region")
    void testGetTopNRegionCities_Success() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true, false);
        when(mockResultSet.getString("City")).thenReturn("Jakarta");
        when(mockResultSet.getString("Country")).thenReturn("Indonesia");
        when(mockResultSet.getString("District")).thenReturn("Jakarta Raya");
        when(mockResultSet.getLong("Population")).thenReturn(8761400L);

        CityReportDAO dao = new CityReportDAO(mockConnection);
        Optional<List<CityReport>> result = dao.getTopNRegionCities("Southeast Asia", 3);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals("Jakarta", result.get().get(0).getName());

        verify(mockPreparedStatement, times(1)).setObject(1, "Southeast Asia");
        verify(mockPreparedStatement, times(1)).setObject(2, 3);
        verify(mockPreparedStatement, times(1)).executeQuery();
    }

    @Test
    @DisplayName("[Req 15] Successfully retrieves top N cities in a country")
    void testGetTopNCountryCities_Success() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true, false);
        when(mockResultSet.getString("City")).thenReturn("Bangkok");
        when(mockResultSet.getString("Country")).thenReturn("Thailand");
        when(mockResultSet.getString("District")).thenReturn("Bangkok");
        when(mockResultSet.getLong("Population")).thenReturn(6320174L);

        CityReportDAO dao = new CityReportDAO(mockConnection);
        Optional<List<CityReport>> result = dao.getTopNCountryCities("Thailand", 2);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals("Bangkok", result.get().get(0).getName());

        verify(mockPreparedStatement, times(1)).setObject(1, "Thailand");
        verify(mockPreparedStatement, times(1)).setObject(2, 2);
        verify(mockPreparedStatement, times(1)).executeQuery();
    }

    @Test
    @DisplayName("[Req 16] Successfully retrieves top N cities in a district")
    void testGetTopNDistrictCities_Success() throws SQLException {
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockPreparedStatement);
        when(mockPreparedStatement.executeQuery()).thenReturn(mockResultSet);

        when(mockResultSet.next()).thenReturn(true, false);
        when(mockResultSet.getString("City")).thenReturn("Bangkok");
        when(mockResultSet.getString("Country")).thenReturn("Thailand");
        when(mockResultSet.getString("District")).thenReturn("Bangkok");
        when(mockResultSet.getLong("Population")).thenReturn(6320174L);

        CityReportDAO dao = new CityReportDAO(mockConnection);
        Optional<List<CityReport>> result = dao.getTopNDistrictCities("Bangkok", 1);

        assertTrue(result.isPresent());
        assertEquals(1, result.get().size());
        assertEquals("Bangkok", result.get().get(0).getName());

        verify(mockPreparedStatement, times(1)).setObject(1, "Bangkok");
        verify(mockPreparedStatement, times(1)).setObject(2, 1);
        verify(mockPreparedStatement, times(1)).executeQuery();
    }

}