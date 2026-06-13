package com.jhaman.myFirstProject;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class healthController {
    @RequestMapping(value = "/health", method = RequestMethod.GET)
    public String healthcheck(){
        return "OK, Running ";
    }
}
