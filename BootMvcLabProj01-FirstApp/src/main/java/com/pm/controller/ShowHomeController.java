package com.pm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class ShowHomeController {
	
//	@RequestMapping("/home")
//	public String launchHomePage() {
//		return "Welcome";
//	}
	
	
	@RequestMapping("/")
	public String launchHomePage() {
		return "welcome"; //the name should matching to your .jsp file
	}

}
