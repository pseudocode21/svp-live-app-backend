package com.svplive.svp_live_backend.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import org.springframework.jdbc.core.JdbcTemplate;
@Configuration
public class ErpDataSourceConfig {

    @Bean(name = "erpDataSourceProperties")
    @ConfigurationProperties("erp.datasource")
    public DataSourceProperties erpDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Bean(name = "erpDataSource")
    public DataSource erpDataSource(
            @Qualifier("erpDataSourceProperties") DataSourceProperties properties) {
        return properties.initializeDataSourceBuilder().build();
    }

    @Bean(name = "erpJdbcTemplate")
    public JdbcTemplate erpJdbcTemplate(
            @Qualifier("erpDataSource") DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
