package com.devops.group17;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.DriverManager;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@DisplayName("Connection Unit Tests")
class ConnectionTest {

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
        System.clearProperty("db.location");
        Thread.interrupted();
    }

    @Test
    void testGetConnection_DefaultUsesSystemProperty() {
        System.setProperty("db.location", "test-host:3306");
        java.sql.Connection mockCon = mock(java.sql.Connection.class);

        try (MockedStatic<DriverManager> mockedDm = mockStatic(DriverManager.class)) {
            mockedDm.when(() -> DriverManager.getConnection(anyString(), anyString(), anyString()))
                    .thenReturn(mockCon);

            java.sql.Connection result = Connection.getConnection();
            assertSame(mockCon, result);
            assertTrue(outContent.toString().contains("Successfully connected to test-host:3306"));
        }
    }

    @Test
    void testGetConnection_RetriesAndReturnsNullOnFailure() {
        java.sql.Connection result = Connection.getConnection("127.0.0.1:1", 1, 2);
        assertNull(result);
        assertTrue(outContent.toString().contains("Failed to connect to database attempt 0"));
        assertTrue(outContent.toString().contains("Failed to connect to database attempt 1"));
    }

    @Test
    void testGetConnection_HandlesInterruptedExceptionDuringRetry() {
        Thread.currentThread().interrupt();
        java.sql.Connection result = Connection.getConnection("127.0.0.1:1", 50, 2);
        assertNull(result);
        assertTrue(outContent.toString().contains("Thread interrupted? Should not happen."));
    }
}
