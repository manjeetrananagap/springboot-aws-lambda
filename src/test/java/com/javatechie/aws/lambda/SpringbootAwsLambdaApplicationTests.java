package com.javatechie.aws.lambda;

import com.javatechie.aws.lambda.domain.Order;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SpringbootAwsLambdaApplicationTests {

	@Autowired
	private Supplier<List<Order>> orders;

	@Autowired
	private Function<String, List<Order>> findOrderByName;

	@Test
	void contextLoads() {
		assertNotNull(orders);
		assertNotNull(findOrderByName);
	}

	@Test
	void testOrdersFunction() {
		List<Order> result = orders.get();
		assertNotNull(result);
		assertEquals(4, result.size());
	}

	@Test
	void testFindOrderByNameWithValidInput() {
		List<Order> result = findOrderByName.apply("Book");
		assertNotNull(result);
		assertEquals(2, result.size());
		assertTrue(result.stream().allMatch(order -> "Book".equals(order.getName())));
	}

	@Test
	void testFindOrderByNameWithNullInput() {
		List<Order> result = findOrderByName.apply(null);
		assertNotNull(result);
		assertTrue(result.isEmpty());
	}

	@Test
	void testFindOrderByNameWithEmptyInput() {
		List<Order> result = findOrderByName.apply("");
		assertNotNull(result);
		assertTrue(result.isEmpty());
	}

	@Test
	void testFindOrderByNameWithNonExistentName() {
		List<Order> result = findOrderByName.apply("NonExistent");
		assertNotNull(result);
		assertTrue(result.isEmpty());
	}

}
