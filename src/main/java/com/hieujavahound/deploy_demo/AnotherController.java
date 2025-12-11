package com.hieujavahound.deploy_demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/another-controller")
public class AnotherController {
    @GetMapping
    public String greet() {
        return "And this is another controller";
    }
}