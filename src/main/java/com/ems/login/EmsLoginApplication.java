package com.ems.login;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone;

@SpringBootApplication
public class EmsLoginApplication {
    public static void main(String[] args) {
        // PostgreSQL rejects the legacy Asia/Calcutta zone ID used by some JDK installs.
        // UTC keeps JDBC startup and persisted timestamps consistent across environments.
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
        SpringApplication.run(EmsLoginApplication.class, args);
    }
}
