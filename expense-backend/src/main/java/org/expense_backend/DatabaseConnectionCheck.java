package org.expense_backend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
import java.sql.Connection;

@Configuration
public class DatabaseConnectionCheck {

    @Bean
    CommandLineRunner checkDatabase(DataSource dataSource) {
        return args -> {
            try (Connection connection = dataSource.getConnection()) {

                System.out.println("DATABASE CONNECTED SUCCESSFULLY");

                System.out.println("Database Name: "
                        + connection.getCatalog());

            } catch (Exception e) {

                System.out.println("DATABASE CONNECTION FAILED");
                e.printStackTrace();
            }
        };
    }
}
