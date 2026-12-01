package com.devops.group17;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@DisplayName("App Unit Tests")
class AppTest {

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
    void testMain_NoArgs_NullConnection() {
        try (MockedStatic<Connection> mockedConn = mockStatic(Connection.class)) {
            mockedConn.when(Connection::getConnection).thenReturn(null);

            App.main(new String[]{});

            assertTrue(outContent.toString().contains("Failed to establish database connection after all retries."));
            mockedConn.verify(Connection::getConnection);
        }
    }

    @Test
    void testMain_OneArg_UsesDefaultDelay() throws SQLException {
        java.sql.Connection mockCon = mock(java.sql.Connection.class);
        PreparedStatement mockPstmt = mock(PreparedStatement.class);
        Statement mockStmt = mock(Statement.class);
        ResultSet mockRs = mock(ResultSet.class);

        when(mockCon.prepareStatement(anyString())).thenReturn(mockPstmt);
        when(mockCon.createStatement()).thenReturn(mockStmt);
        when(mockPstmt.executeQuery()).thenReturn(mockRs);
        when(mockStmt.executeQuery(anyString())).thenReturn(mockRs);
        when(mockRs.next()).thenReturn(false);

        try (MockedStatic<Connection> mockedConn = mockStatic(Connection.class)) {
            mockedConn.when(() -> Connection.getConnection("localhost:33060", 10000)).thenReturn(mockCon);

            App.main(new String[]{"localhost:33060"});

            mockedConn.verify(() -> Connection.getConnection("localhost:33060", 10000));
            verify(mockCon).close();
        }
    }

    @Test
    void testMain_TwoArgs_HandlesCloseException() throws SQLException {
        java.sql.Connection mockCon = mock(java.sql.Connection.class);
        PreparedStatement mockPstmt = mock(PreparedStatement.class);
        Statement mockStmt = mock(Statement.class);
        ResultSet mockRs = mock(ResultSet.class);

        when(mockCon.prepareStatement(anyString())).thenReturn(mockPstmt);
        when(mockCon.createStatement()).thenReturn(mockStmt);
        when(mockPstmt.executeQuery()).thenReturn(mockRs);
        when(mockStmt.executeQuery(anyString())).thenReturn(mockRs);
        when(mockRs.next()).thenReturn(false);
        doThrow(new SQLException("Close failed")).when(mockCon).close();

        try (MockedStatic<Connection> mockedConn = mockStatic(Connection.class)) {
            mockedConn.when(() -> Connection.getConnection("localhost:33060", 0)).thenReturn(mockCon);

            App.main(new String[]{"localhost:33060", "0"});

            assertTrue(outContent.toString().contains("Error closing connection to database"));
            mockedConn.verify(() -> Connection.getConnection("localhost:33060", 0));
        }
    }
}
