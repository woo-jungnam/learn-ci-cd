package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
class DemoApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void contextLoads() {
	}

	@Test
	void testGetAllProducts() throws Exception {
		mockMvc.perform(get("/api/products"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.length()").value(2))
				.andExpect(jsonPath("$[0].name").value("Laptop Dell"))
				.andExpect(jsonPath("$[1].name").value("iPhone 15"));
	}

	@Test
	void testAddProduct_Success() throws Exception {
		String validProductJson = """
				{
					"id": "3",
					"name": "Mechanical Keyboard",
					"price": 89.99,
					"quantity": 25
				}
				""";

		mockMvc.perform(post("/api/products")
				.contentType(MediaType.APPLICATION_JSON)
				.content(validProductJson))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.name").value("Mechanical Keyboard"))
				.andExpect(jsonPath("$.price").value(89.99));
	}

	@Test
	void testAddProduct_ValidationError() throws Exception {
		String invalidProductJson = """
				{
					"id": "4",
					"name": "Invalid Price Product",
					"price": -5.0,
					"quantity": 10
				}
				""";

		mockMvc.perform(post("/api/products")
				.contentType(MediaType.APPLICATION_JSON)
				.content(invalidProductJson))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.error").value("Price must be greater than 0"));
	}

	@Test
	void testGetTotalValue() throws Exception {
		mockMvc.perform(get("/api/products/total-value"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.totalInventoryValue").exists());
	}
}
