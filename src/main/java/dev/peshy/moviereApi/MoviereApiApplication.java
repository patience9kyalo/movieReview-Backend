package dev.peshy.moviereApi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
//@RestController//an annotation that makes us know that this class is actually a REST API controller and not another class.
public class MoviereApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(MoviereApiApplication.class, args);
	}

//	@GetMapping("/")//this annotation lets us know that the hello()method is a get point
//	public String hello() {
//		return "Hello World!";
//	}

}
