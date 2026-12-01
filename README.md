# Population Reporting System - DevOps Group 17

[![Build Status (master)](https://github.com/aunt-htoo-aung/DevOpsGroup17/actions/workflows/main.yml/badge.svg?branch=master)](https://github.com/aunt-htoo-aung/DevOpsGroup17/actions/workflows/main.yml?query=branch%3Amaster)

[![Build Status (develop)](https://github.com/aunt-htoo-aung/DevOpsGroup17/actions/workflows/main.yml/badge.svg?branch=develop)](https://github.com/aunt-htoo-aung/DevOpsGroup17/actions/workflows/main.yml?query=branch%3Adevelop)

[![codecov](https://codecov.io/gh/aunt-htoo-aung/DevOpsGroup17/branch/master/graph/badge.svg)](https://codecov.io/gh/aunt-htoo-aung/DevOpsGroup17/tree/master)

[![GitHub Release](https://img.shields.io/github/v/release/aunt-htoo-aung/DevOpsGroup17?include_prereleases&label=Release&logo=github&color=blue)](https://github.com/aunt-htoo-aung/DevOpsGroup17/releases)

[![License: Apache 2.0](https://img.shields.io/badge/License-Apache_2.0-blue.svg)](LICENSE)

## 📌 Project Overview

The **Population Reporting System** provides demographic insights across 32 core requirements categorized into six reporting areas:

1. **Country Reports**: All countries sorted by population globally, by continent, or by region, including Top N limits.
2. **City Reports**: All cities sorted by population globally, by continent, region, country, or district, including Top N limits.
3. **Capital City Reports**: Capital cities sorted by population globally, by continent, or by region, including Top N limits.
4. **Population Distribution Reports**: Population breakdown living in cities vs. outside cities per continent, region, and country.
5. **Total Population Lookups**: Exact population counts for the world, continents, regions, countries, districts, and cities.
6. **Global Language Distribution**: Total speakers and percentage of world population for Chinese, English, Hindi, Spanish, and Arabic.

---

## 🛠️ System Architecture & Tech Stack

- **Programming Language**: Java 25 (OpenJDK / Eclipse Temurin)
- **Build Tool**: Apache Maven (`pom.xml` assembly plugin)
- **Database**: MySQL Latest (`world` database)
- **Containerization**: Docker & Docker Compose
- **Continuous Integration**: GitHub Actions CI (`.github/workflows/main.yml`)
- **Agile Task Tracking**: GitHub Issues & Project

---

## 🌿 Branching Strategy (GitFlow)

Our repository enforces strict **GitFlow** branching conventions:

- **`master`**: Production-ready releases only. Direct commits prohibited.
- **`release`**: Pre-release staging branch for validation before merging to master.
- **`develop`**: Primary integration branch for ongoing development.
- **`feature/*`**: Short-lived feature branches created for specific user stories (e.g., `feature/language-report`). Merged into `develop` via peer-reviewed Pull Requests.

---

## ✅ Requirements Implemented

32 requirements of 32 have been implemented, which is 100.0%.

| ID  | Name                                                                                                                                                                                          | Met | Screenshot                  |
| --- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --- | --------------------------- |
| 1   | All the countries in the world organised by largest population to smallest.                                                                                                                   | Yes | ![Req 1](result/req01.png)  |
| 2   | All the countries in a continent organised by largest population to smallest.                                                                                                                 | Yes | ![Req 2](result/req02.png)  |
| 3   | All the countries in a region organised by largest population to smallest.                                                                                                                    | Yes | ![Req 3](result/req03.png)  |
| 4   | The top N populated countries in the world where N is provided by the user.                                                                                                                   | Yes | ![Req 4](result/req04.png)  |
| 5   | The top N populated countries in a continent where N is provided by the user.                                                                                                                 | Yes | ![Req 5](result/req05.png)  |
| 6   | The top N populated countries in a region where N is provided by the user.                                                                                                                    | Yes | ![Req 6](result/req06.png)  |
| 7   | All the cities in the world organised by largest population to smallest.                                                                                                                      | Yes | ![Req 7](result/req07.png)  |
| 8   | All the cities in a continent organised by largest population to smallest.                                                                                                                    | Yes | ![Req 8](result/req08.png)  |
| 9   | All the cities in a region organised by largest population to smallest.                                                                                                                       | Yes | ![Req 9](result/req09.png)  |
| 10  | All the cities in a country organised by largest population to smallest.                                                                                                                      | Yes | ![Req 10](result/req10.png) |
| 11  | All the cities in a district organised by largest population to smallest.                                                                                                                     | Yes | ![Req 11](result/req11.png) |
| 12  | The top N populated cities in the world where N is provided by the user.                                                                                                                      | Yes | ![Req 12](result/req12.png) |
| 13  | The top N populated cities in a continent where N is provided by the user.                                                                                                                    | Yes | ![Req 13](result/req13.png) |
| 14  | The top N populated cities in a region where N is provided by the user.                                                                                                                       | Yes | ![Req 14](result/req14.png) |
| 15  | The top N populated cities in a country where N is provided by the user.                                                                                                                      | Yes | ![Req 15](result/req15.png) |
| 16  | The top N populated cities in a district where N is provided by the user.                                                                                                                     | Yes | ![Req 16](result/req16.png) |
| 17  | All the capital cities in the world organised by largest population to smallest.                                                                                                              | Yes | ![Req 17](result/req17.png) |
| 18  | All the capital cities in a continent organised by largest population to smallest.                                                                                                            | Yes | ![Req 18](result/req18.png) |
| 19  | All the capital cities in a region organised by largest to smallest.                                                                                                                          | Yes | ![Req 19](result/req19.png) |
| 20  | The top N populated capital cities in the world where N is provided by the user.                                                                                                              | Yes | ![Req 20](result/req20.png) |
| 21  | The top N populated capital cities in a continent where N is provided by the user.                                                                                                            | Yes | ![Req 21](result/req21.png) |
| 22  | The top N populated capital cities in a region where N is provided by the user.                                                                                                               | Yes | ![Req 22](result/req22.png) |
| 23  | The population of people, people living in cities, and people not living in cities in each continent.                                                                                         | Yes | ![Req 23](result/req23.png) |
| 24  | The population of people, people living in cities, and people not living in cities in each region.                                                                                            | Yes | ![Req 24](result/req24.png) |
| 25  | The population of people, people living in cities, and people not living in cities in each country.                                                                                           | Yes | ![Req 25](result/req25.png) |
| 26  | The total population of the world.                                                                                                                                                            | Yes | ![Req 26](result/req26.png) |
| 27  | The total population of a continent.                                                                                                                                                          | Yes | ![Req 27](result/req27.png) |
| 28  | The total population of a region.                                                                                                                                                             | Yes | ![Req 28](result/req28.png) |
| 29  | The total population of a country.                                                                                                                                                            | Yes | ![Req 29](result/req29.png) |
| 30  | The total population of a district.                                                                                                                                                           | Yes | ![Req 30](result/req30.png) |
| 31  | The total population of a city.                                                                                                                                                               | Yes | ![Req 31](result/req31.png) |
| 32  | The total number of people who speak Chinese, English, Hindi, Spanish, and Arabic, along with the percentage of the world population, organised from greatest to smallest number of speakers. | Yes | ![Req 32](result/req32.png) |

## Individual Contribution Spreadsheet

**Group Name:** Group 17

The following table records individual contributions. The team agreed the scores before submission.

| Matric | Code Review 1 | Code Review 2 |
| --- | ---: | ---: |
| 40840479 | 17 | 19 |
| 40840493 | 16.6 | 16.6 |
| 40840478 | 16.8 | 17 |
| 40858557 | 16.7 | 16.7 |
| 40858558 | 16.7 | 16.7 |
| 40862401 | 16.2 | 14 |
| **Total** | **100** | **100** |
