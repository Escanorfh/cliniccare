package com.cliniccare.config;

import org.junit.jupiter.api.Test;

import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class DatabaseConfigTest {

    @Test
    void testDatabaseConnection() throws Exception {
        try (Connection conn = DatabaseConfig.getConnection()) {
            assertNotNull(conn);
            assertFalse(conn.isClosed());
        }
    }
}