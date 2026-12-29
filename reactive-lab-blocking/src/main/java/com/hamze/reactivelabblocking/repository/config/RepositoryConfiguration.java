package com.hamze.reactivelabblocking.repository.config;

import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Order(0)
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = {"com.hamze.reactivelabblocking.repository.api"})
@EntityScan(basePackages = "com.hamze.reactivelabblocking.domain.entity")
public class RepositoryConfiguration {
}
