package net.projectsync.eventmanagement_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// @EntityScan(basePackageClasses = { EventmanagementApiApplication.class, Jsr310Converters.class })
public class EventmanagementApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(EventmanagementApiApplication.class, args);
	}
}

/**
 * Refer Entity Mappings, Schema and Postman collection at root path of this project
 */

/**
 * Jsr310Converters.class --> helps with serialization and deserialization of ZonedDateTime used in entity classes
 * Added dependency --> jackson-datatype-jsr310 and <hibernate.version>5.6.15.Final</hibernate.version>
 */

/*
| Feature           | `@RestController`                           | `@RepositoryRestController`                           |
| ----------------- | ------------------------------------------- | ----------------------------------------------------- |
| Origin            | Spring MVC                                  | Spring Data REST                                      |
| Purpose           | Build custom REST APIs from scratch         | Extend/customize auto-exposed repository APIs         |
| Endpoint mapping  | You define everything (`@GetMapping`, etc.) | Augments repository resources                         |
| Response handling | Direct object or `ResponseEntity`           | Must use `ResponseEntity` for proper HAL/JSON support |
*/

/**
 * TODO: Use HATEOS instead of HAL browser
 * Steps to access HAL browser:
 * URL: http://localhost:8080/explorer
 * Enter 'http://localhost:8080/events' url in 'Edit Headers' field and click 'Go'
 */
