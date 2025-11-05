package com.pm.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.validation.support.BindingAwareModelMap;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class ShowHomeController {
	
	//#1
	@RequestMapping("/process")
	public String process(Map<String,Object> map) {
		System.out.println("ShowHomeController.process()::ShareMemory object class name:: "+map.getClass() );
		map.put("attr1", "val1");
		map.put("sysDt", LocalDateTime.now());
		//return LV
		return "show_data"; //the name should matching to your .jsp file
	}
	
	
	
	//#2
	/*
	@RequestMapping("/process")
	public String process(Model model)//this is best practice because Model(i) is spring API specific interface i.e. makes the code as invasive code 
	 {
		System.out.println("ShowHomeController.process()::ShareMemory object class name:: "+model.getClass());
	    //add model attribute o shared memory
		model.addAttribute("attr1", "val1");
		model.addAttribute("sysDt", LocalDateTime.now());
		
		
		//return LVN
		return "show_data";
	 }
	*/	
	
	//#3
	/*
	@RequestMapping("/process")
	public String process(ModelMap model)//this is not a good practice because ModelMap is spring API class i.e. code became invasive
	{
		System.out.println("ShowHomeController.process()::ShareMemory object class name:: "+model.getClass());
	    //add model attribute o shared memory
		model.addAttribute("attr1", "val1");
		model.addAttribute("sysDt", LocalDateTime.now());
		
		
		//return LVN
		return "show_data";
		*/
	
	
	//#4
	//taking handler method return type as a Model(I)
	/*
	@RequestMapping("/process")
	public Model process()//this is not a good practice because ModelMap is spring API class i.e. code became invasive
	{
		Model model = new BindingAwareModelMap();//MANUALLY CREATED SHARED MEMORY
	    //add model attribute o shared memory
		model.addAttribute("attr1", "val1");
		model.addAttribute("sysDt", LocalDateTime.now());
		return model;
		
	}
*/
}
