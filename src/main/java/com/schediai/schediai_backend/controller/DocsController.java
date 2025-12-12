package com.schediai.schediai_backend.controller;

import com.schediai.schediai_backend.service.DocsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/docs")
public class DocsController {

    private final DocsService docsService;

    public DocsController(DocsService docsService) {
        this.docsService = docsService;
    }

    @GetMapping("/{date}")
    public String getDoc(@PathVariable String date) {
        return docsService.readDoc(date);
    }
}