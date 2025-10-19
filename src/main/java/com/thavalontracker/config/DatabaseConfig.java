package com.thavalontracker.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;

@Configuration
public class DatabaseConfig {

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();

        // ✅ Use a file-based SQLite DB for persistence
        // If you want an in-memory DB, use: jdbc:sqlite::memory:
        dataSource.setDriverClassName("org.sqlite.JDBC");
        dataSource.setUrl("jdbc:sqlite:thavalon.db");
        dataSource.setUsername("");
        dataSource.setPassword("");

        return dataSource;
    }
}
