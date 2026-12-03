package com.naresh.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BookController {
	
	@GetMapping("/home")
	public String showHomePage() {
		return "home";
	}
	@GetMapping("response")
	public String getBookInfo(Model model) {
		String books[]=new String[] {"Java","Python","Hibernate","servlet","Spring"};
		model.addAttribute("books",books);
		return "response";
	}
}
