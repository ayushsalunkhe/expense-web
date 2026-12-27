package com.ayush.expense;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/total")
    public String total(@RequestParam double price, @RequestParam int qty) {
        return "Total: "+price*qty;
    }
    
}
