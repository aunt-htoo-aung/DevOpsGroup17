package com.devops.group17.PopulationLookupReport;

import com.devops.group17.utility.Utils;

import java.sql.Connection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service layer for the Population Lookup Report (Requirements 26 - 31).
 * Fetches data from DAO, converts to map format, and prints via Utils.
 */
public class PopulationLookupReportService {

    private final PopulationLookupReportDAO populationLookupReportDAO;

    public PopulationLookupReportService(Connection con) {
        this.populationLookupReportDAO = new PopulationLookupReportDAO(con);
    }

    public PopulationLookupReportService(PopulationLookupReportDAO populationLookupReportDAO) {
        this.populationLookupReportDAO = populationLookupReportDAO;
    }

    /**
     * Displays all Specific Population Lookup Reports (Requirements 26 - 31).
     */
    public void displayAll() {
        displayWorldPopulation();
        displayContinentPopulation("Asia");
        displayRegionPopulation("Eastern Asia");
        displayCountryPopulation("Japan");
        displayDistrictPopulation("Shanghai");
        displayCityPopulation("Tokyo");
    }

    /** [Req 26] Displays the total population of the world. */
    public void displayWorldPopulation() {
        printEntityReport("Total Population of the World",
                populationLookupReportDAO.getWorldPopulation());
    }

    /** [Req 27] Displays the total population of a continent. */
    public void displayContinentPopulation(String continent) {
        printEntityReport("Total Population of Continent: " + continent,
                populationLookupReportDAO.getContinentPopulation(continent));
    }

    /** [Req 28] Displays the total population of a region. */
    public void displayRegionPopulation(String region) {
        printEntityReport("Total Population of Region: " + region,
                populationLookupReportDAO.getRegionPopulation(region));
    }

    /** [Req 29] Displays the total population of a country. */
    public void displayCountryPopulation(String country) {
        printEntityReport("Total Population of Country: " + country,
                populationLookupReportDAO.getCountryPopulation(country));
    }

    /** [Req 30] Displays the total population of a district. */
    public void displayDistrictPopulation(String district) {
        printEntityReport("Total Population of District: " + district,
                populationLookupReportDAO.getDistrictPopulation(district));
    }

    /** [Req 31] Displays the total population of a city. */
    public void displayCityPopulation(String city) {
        printEntityReport("Total Population of City: " + city,
                populationLookupReportDAO.getCityPopulation(city));
    }

    private void printEntityReport(String title, Optional<PopulationLookupReport> report) {
        System.out.println(title);
        Optional<List<Map<String, Object>>> mapData = report.map(r -> {
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("Entity Name", r.getName());
            row.put("Entity Type", r.getEntityType());
            row.put("Total Population", r.getPopulation());
            return List.of(row);
        });
        Utils.printTable(mapData);
    }
}
