package com.devops.group17.integration;

import com.devops.group17.App;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("App Integration Tests")
class AppIntegrationTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outContent;

    @BeforeEach
    void setUp() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testMainRunsAllReportsEndToEnd() {
        App.main(new String[]{"localhost:33060", "0"});

        String output = outContent.toString();
        assertTrue(output.contains("All Countries Worldwide"));
        assertTrue(output.contains("--- All Cities in the World ---"));
        assertTrue(output.contains("Display capital cities in the world"));
        assertTrue(output.contains("Display Continent Population report"));
        assertTrue(output.contains("Total Population of the World"));
        assertTrue(output.contains("Display language report"));
    }
}
