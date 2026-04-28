package com.example.dpa.portfolio;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PortfolioController {

    @GetMapping("/")
    public String form() {
        return "<h1>Portfolio Builder</h1>"
             + "<form action='/portfolio'>"
             + "<label>Name:<br><input name='name' required></label><br><br>"
             + "<label>Summary:<br><textarea name='summary' required></textarea></label><br><br>"
             + "<button type='submit'>Display</button>"
             + "</form>";
    }

    @GetMapping("/portfolio")
    public String display(@RequestParam String name, @RequestParam String summary) {
        return "<h1>Portfolio</h1>"
             + "<p><strong>Name:</strong> " + name + "</p>"
             + "<p><strong>Summary:</strong> " + summary + "</p>"
             + "<a href='/'>Back</a>";
    }
}

