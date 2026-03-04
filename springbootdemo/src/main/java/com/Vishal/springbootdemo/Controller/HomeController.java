package com.Vishal.springbootdemo.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "API is running. Try /lpu or /products";
    }

    @GetMapping("/lpu")
    public String hello() {
        return "Hello LPU Student";
    }
}
