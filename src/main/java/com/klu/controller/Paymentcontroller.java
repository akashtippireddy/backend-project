package com.klu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.model.Payment;
import com.klu.service.PaymentService;

@RestController
@RequestMapping("/api/payment")

public class Paymentcontroller {
	@Autowired
	private PaymentService py;
	public Payment makePayment(@RequestBody Payment p) {
		return py.processPayment(p);
		
	}

}
