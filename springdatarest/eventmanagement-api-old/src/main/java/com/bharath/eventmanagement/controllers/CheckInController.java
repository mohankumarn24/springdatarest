package com.bharath.eventmanagement.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CheckInController {

    @GetMapping
    public String welcome() {

        return "hello, world";
    }
}
