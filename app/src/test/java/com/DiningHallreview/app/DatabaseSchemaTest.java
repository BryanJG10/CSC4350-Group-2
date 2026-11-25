
package com.DiningHallreview.app;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest(properties = "spring.jpa.hibernate.ddl-auto=none")
class DatabaseSchemaTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void inspectDatabaseSchema() {

        System.out.println("\n===== DATABASE SCHEMA =====");

        jdbcTemplate.queryForList("""
            SELECT table_schema, table_name, column_name,
                   data_type, is_nullable
            FROM information_schema.columns
            WHERE table_schema NOT IN
                ('pg_catalog', 'information_schema')
            ORDER BY table_schema, table_name, ordinal_position
            """).forEach(System.out::println);

        System.out.println("===== END SCHEMA =====");
    }
}
