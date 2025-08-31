package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class QuoteController {
	@Autowired
	private QuoteService qs;
	
	@GetMapping("/quote")
	public String showQuote(Model m) {
		m.addAttribute("message", qs.getRandomQuote());
		return "quote";
	}

}
