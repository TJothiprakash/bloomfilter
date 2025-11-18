package com.jp.bloomfilter.controller;

import com.jp.bloomfilter.service.BloomFilterService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bloom")
public class BloomController {

    private final BloomFilterService service;

    public BloomController(BloomFilterService service) {
        this.service = service;
    }

    @PostMapping("/add/{value}")
    public String add(@PathVariable String value) {
        return service.add(value) ? "Added" : "Maybe exists";
    }

    @GetMapping("/check/{value}")
    public String check(@PathVariable String value) {
        return service.mightContain(value)
                ? "Might exist"
                : "Not exist";
    }
}
