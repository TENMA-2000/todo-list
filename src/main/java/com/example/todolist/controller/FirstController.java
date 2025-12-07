package com.example.todolist.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
//@RequestMapping("/")
public class FirstController {
	@GetMapping("/")
	public String first() {
		return "firstView";
	}
	
}
