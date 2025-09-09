package com.testingautomation.testingautomationplatform;

import com.intuit.karate.junit5.Karate;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest(
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
    classes = com.testingautomation.testingautomationplatform.TestingAutomationPlatformApplication.class
)
@TestPropertySource(
    properties = {
        "spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1",
        "spring.datasource.driverClassName=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.sql.init.mode=always"
    }
)
public class KarateE2ETest {

    @LocalServerPort
    private int port;

    @Karate.Test
    Karate runE2ETests() {
        return Karate.run("classpath:karate/E2E.feature").systemProperty("server.port", "" + port);
    }
}
