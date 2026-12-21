package com.dpi.cybersec;

import jakarta.validation.constraints.Size;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Validated
public class HelloController {

	private final GreetingRepository greetingRepository;

	public HelloController(GreetingRepository greetingRepository) {
		this.greetingRepository = greetingRepository;
	}

	@GetMapping("/hello")
	public String hello(@RequestParam(defaultValue = "World") @Size(min = 1, max = 50) String name) {
		greetingRepository.save(new Greeting(name));
		return "Hello " + name;
	}

	@GetMapping("/json")
	public GreetingResponse json(@RequestParam(defaultValue = "World") @Size(min = 1, max = 50) String name) {
		greetingRepository.save(new Greeting(name));
		return new GreetingResponse("Hello " + name, name);
	}

	public record GreetingResponse(String message, String name) {
	}
}
