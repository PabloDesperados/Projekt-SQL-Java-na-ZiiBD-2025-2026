package pl.edu.sqljava.util;

import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.boot.CommandLineRunner;

import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;

@Component
public class DatabaseInitializer implements CommandLineRunner {
    private final JdbcTemplate jdbc;

    public DatabaseInitializer(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    @Override
    public void run(String... args) throws Exception {
        boolean exists = false;
        try {
            Integer cnt = jdbc.queryForObject("SELECT COUNT(*) FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_NAME = 'CZYTELNICY'", Integer.class);
            exists = cnt != null && cnt > 0;
        } catch (Exception ignored) {}

        if (!exists) {
            try {
                Integer cnt = jdbc.queryForObject("SELECT COUNT(*) FROM user_tables WHERE table_name = 'CZYTELNICY'", Integer.class);
                exists = cnt != null && cnt > 0;
            } catch (Exception ignored) {}
        }

        if (!exists) {
            System.out.println("Initializing database from classpath db/init.sql");
            ClassPathResource r = new ClassPathResource("db/init.sql");
            String sql = new String(r.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            // naive split by semicolon
            Stream.of(sql.split(";"))
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .forEach(stmt -> {
                        try {
                            jdbc.execute(stmt);
                        } catch (Exception e) {
                            System.out.println("Failed to execute statement: " + stmt + " -> " + e.getMessage());
                        }
                    });
            System.out.println("Database initialized");
        } else {
            System.out.println("Database already present, skipping init");
        }
    }
}
