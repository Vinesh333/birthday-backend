package com.vines.birthdaygift;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/wish")
@CrossOrigin(origins = "http://localhost:3000")
public class WishController {

    @GetMapping
    public Map<String, String> getWish() {
        return Map.of("message", "🎉 Happy Birthday to the most amazing person ever! 🎂 You deserve all the love and happiness!");
    }
}
