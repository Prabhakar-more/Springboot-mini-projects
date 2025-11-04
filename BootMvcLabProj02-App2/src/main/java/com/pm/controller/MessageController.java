package com.pm.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.*;

@Controller
public class MessageController {

    @GetMapping("/messages")
    public String showMessages(Model model) {
        // Create a list of messages
        List<String> messages = Arrays.asList(
                "Welcome!",
                "Spring Boot is fun!",
                "Keep Learning",
                "You are doing great!"
        );

        // Add the list to the model
        model.addAttribute("messagesList", messages);

        // Return JSP view name
        return "messages";
    }
}
