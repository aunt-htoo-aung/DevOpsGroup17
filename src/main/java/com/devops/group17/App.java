package com.devops.group17;

import com.devops.group17.Capital_City_Report.CapitalCityReportService;
import com.devops.group17.CityReport.CityReportService;
import com.devops.group17.CountryReport.CountryReportService;
import com.devops.group17.LanguageReport.LanguageReportService;
import com.devops.group17.PopulationLookupReport.PopulationLookupReportService;
import com.devops.group17.Population_Report.PopulationReportService;

public class App {
    public static void main(String[] args) {

        // Get database connection
        java.sql.Connection con;
        if (args.length < 1) {
            con = Connection.getConnection();
        } else {
            String location = args[0];
            int delay = args.length > 1 ? Integer.parseInt(args[1]) : 10000;
            con = Connection.getConnection(location, delay);
        }

        if (con != null) {
            try {
                CountryReportService countryReportService = new CountryReportService(con);
                CityReportService cityReportService = new CityReportService(con);
                CapitalCityReportService capitalCityReportService = new CapitalCityReportService(con);
                PopulationReportService populationReportService = new PopulationReportService(con);
                PopulationLookupReportService populationLookupReportService = new PopulationLookupReportService(con);
                LanguageReportService languageReportService = new LanguageReportService(con);

                countryReportService.displayAll();
                cityReportService.displayAll();
                capitalCityReportService.displayAll();
                populationReportService.displayAll();
                populationLookupReportService.displayAll();
                languageReportService.displayAll();
            } finally {
                try {
                    con.close();
                } catch (Exception e) {
                    System.out.println("Error closing connection to database");
                }
            }
        } else {
            System.out.println("Failed to establish database connection after all retries.");
        }
    }
}
