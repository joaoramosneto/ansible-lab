
package com.example.ansible_lab.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Ansible Lab!";
    }

    @GetMapping("/health")
    public String health() {
        return "UP";
    }
}
