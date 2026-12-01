package com.DiningHallreview.app;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIf;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import java.nio.file.Files;
import java.nio.file.Path;

/**
 * SchemaValidationTests.java
 *
 * Starts the app against the configured database with ddl-auto set to
 * validate, which makes hibernate compare every entity, table and column name
 * with what is actually there. If a name or a type disagrees, the context
 * fails and the test goes red.
 *
 * This is the check the earlier model was missing: the in-memory tests build a
 * schema from our own annotations, so they cannot notice a mismatch with the
 * shared database.
 *
 * Skipped when no database is configured, so the suite still runs for anyone
 * without an .env file.
 */
@SpringBootTest
@TestPropertySource(properties = {
        "spring.jpa.hibernate.ddl-auto=validate",
        "app.seed-demo-data=false"
})
@EnabledIf("databaseConfigured")
class SchemaValidationTests {

    @Test
    void theEntitiesMatchTheSharedSchema() {
        // getting here means hibernate accepted the mapping, so there is
        // nothing left to assert
    }

    static boolean databaseConfigured() {
        return Files.isRegularFile(Path.of(".env")) || Files.isRegularFile(Path.of("app", ".env"));
    }
}
