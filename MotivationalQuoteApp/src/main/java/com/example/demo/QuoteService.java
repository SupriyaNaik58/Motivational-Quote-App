package com.example.demo;



import java.util.Random;

import org.springframework.stereotype.Component;

@Component
public class QuoteService {

	public String[] quotes = {
			"Believe in Yourself!",
			"Stay positive, Work hard, make it happen.",
			"Dream big.",
			"It always seems impossible,until it's done.",
			"Push yourself,because no one else will do it for you.",
			"Dream It, Wish It, Do It."
	};
	
	public String getRandomQuote() {
		Random rd = new Random();
		int index = rd.nextInt(quotes.length);
		return  quotes[index];
	}
}
