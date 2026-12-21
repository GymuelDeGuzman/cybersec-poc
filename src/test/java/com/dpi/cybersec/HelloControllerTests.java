package com.dpi.cybersec;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class HelloControllerTests {

	private MockMvc mockMvc;
	private GreetingRepository greetingRepository;

	@BeforeEach
	void setUp() {
		greetingRepository = mock(GreetingRepository.class);
		mockMvc = MockMvcBuilders.standaloneSetup(new HelloController(greetingRepository)).build();
	}

	@Test
	void helloReturnsHelloWorldText() throws Exception {
		mockMvc.perform(get("/hello"))
			.andExpect(status().isOk())
			.andExpect(content().string("Hello World"));
		verify(greetingRepository).save(any(Greeting.class));
	}

	@Test
	void jsonReturnsHelloWorldMessage() throws Exception {
		mockMvc.perform(get("/json").param("name", "Alice"))
			.andExpect(status().isOk())
			.andExpect(jsonPath("$.message").value("Hello Alice"))
			.andExpect(jsonPath("$.name").value("Alice"));
		verify(greetingRepository).save(any(Greeting.class));
	}
}
