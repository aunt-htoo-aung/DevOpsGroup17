package com.devops.group17.PopulationLookupReport;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Optional;

/**
 * Data Access Object for the Population Lookup Report (Requirements 26 - 31).
 * Executes queries to look up total population for world, continent, region,
 * country, district, and city.
 */
public class PopulationLookupReportDAO {

    private final Connection con;

    public PopulationLookupReportDAO(Connection con) {
        this.con = con;
    }

    /**
     * [Req 26] Retrieves the total population of the world.
     */
    public Optional<PopulationLookupReport> getWorldPopulation() {
        String query = "SELECT SUM(Population) AS TotalPopulation FROM country";
        return queryTotalPopulation("World", "World", query);
    }

    /**
     * [Req 27] Retrieves the total population of a continent.
     */
    public Optional<PopulationLookupReport> getContinentPopulation(String continent) {
        if (continent == null || continent.isBlank()) {
            return Optional.empty();
        }
        String query = "SELECT SUM(Population) AS TotalPopulation FROM country WHERE Continent = ?";
        return queryTotalPopulation(continent.trim(), "Continent", query, continent.trim());
    }

    /**
     * [Req 28] Retrieves the total population of a region.
     */
    public Optional<PopulationLookupReport> getRegionPopulation(String region) {
        if (region == null || region.isBlank()) {
            return Optional.empty();
        }
        String query = "SELECT SUM(Population) AS TotalPopulation FROM country WHERE Region = ?";
        return queryTotalPopulation(region.trim(), "Region", query, region.trim());
    }

    /**
     * [Req 29] Retrieves the total population of a country.
     */
    public Optional<PopulationLookupReport> getCountryPopulation(String country) {
        if (country == null || country.isBlank()) {
            return Optional.empty();
        }
        String query = "SELECT Population AS TotalPopulation FROM country WHERE Name = ?";
        return queryTotalPopulation(country.trim(), "Country", query, country.trim());
    }

    /**
     * [Req 30] Retrieves the total population of a district.
     */
    public Optional<PopulationLookupReport> getDistrictPopulation(String district) {
        if (district == null || district.isBlank()) {
            return Optional.empty();
        }
        String query = "SELECT SUM(Population) AS TotalPopulation FROM city WHERE District = ?";
        return queryTotalPopulation(district.trim(), "District", query, district.trim());
    }

    /**
     * [Req 31] Retrieves the total population of a city.
     */
    public Optional<PopulationLookupReport> getCityPopulation(String city) {
        if (city == null || city.isBlank()) {
            return Optional.empty();
        }
        String query = "SELECT Population AS TotalPopulation FROM city WHERE Name = ? ORDER BY Population DESC LIMIT 1";
        return queryTotalPopulation(city.trim(), "City", query, city.trim());
    }

    private Optional<PopulationLookupReport> queryTotalPopulation(
            String entityName, String entityType, String query, String... params) {
        try (PreparedStatement pstmt = con.prepareStatement(query)) {
            for (int i = 0; i < params.length; i++) {
                pstmt.setString(i + 1, params[i]);
            }
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next() && rs.getObject("TotalPopulation") != null) {
                    PopulationLookupReport report = new PopulationLookupReport();
                    report.setName(entityName);
                    report.setEntityType(entityType);
                    report.setPopulation(rs.getLong("TotalPopulation"));
                    return Optional.of(report);
                }
            }
            return Optional.empty();
        } catch (Exception e) {
            System.out.println("Failed to execute " + entityType.toLowerCase() + " population lookup query");
            System.out.println(e.getMessage());
            return Optional.empty();
        }
    }
}
