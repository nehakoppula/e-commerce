package com.cts.ecommerce.controller;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PaymentControllerUnitTest {
	@Test
	void paymentPage_returnsView() {
		PaymentController controller = new PaymentController();
		String view = controller.paymentPage();
		assertThat(view).isEqualTo("payment");
	}
}
