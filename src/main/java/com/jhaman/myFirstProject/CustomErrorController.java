package com.jhaman.myFirstProject;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomErrorController {

    @GetMapping("/error")
    public String home() {
        return "error";
    }
}