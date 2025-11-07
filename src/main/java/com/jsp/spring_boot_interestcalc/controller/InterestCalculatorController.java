package com.jsp.spring_boot_interestcalc.controller;

import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import p.Customer;

@Controller
public class InterestCalculatorController {

	@RequestMapping("/CalculateInterest")
	public String calculateInterest(@RequestParam Map<String, String> paramMap, Model model) {
		int p = Integer.parseInt((String) paramMap.get("amount"));
		int n = Integer.parseInt((String) paramMap.get("time"));
		int r = Integer.parseInt((String) paramMap.get("rate"));
		double si = (p * n * r) / 100;

		Customer c = new Customer();
		c.setName((String) paramMap.get("name"));
		c.setPhone((String) paramMap.get("phone"));
		c.setAmount(p);
		c.setRate(r);
		c.setTime(n); 
		c.setInterestAmount(si); 
		model.addAttribute("Customer", c);
		return "Interest.jsp";
	}
	
	@RequestMapping("/")
	public String interset() {
		return "Input.jsp";
	}
}