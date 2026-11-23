package pl.edu.vistula.Project2ArtemMatyrin;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Products API for Vistula", version = "1.0", description = "Products Information"))
public class Project2ArtemMatyrinApplication {

	public static void main(String[] args) {
		SpringApplication.run(Project2ArtemMatyrinApplication.class, args);
	}

}
