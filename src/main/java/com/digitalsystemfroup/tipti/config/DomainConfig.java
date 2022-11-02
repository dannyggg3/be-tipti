package com.digitalsystemfroup.tipti.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;


@Configuration
@EntityScan("com.digitalsystemfroup.tipti.domain")
@EnableJpaRepositories("com.digitalsystemfroup.tipti.repos")
@EnableTransactionManagement
public class DomainConfig {
}
