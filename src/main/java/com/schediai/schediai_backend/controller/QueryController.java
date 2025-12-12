package com.schediai.schediai_backend.controller;

import com.schediai.schediai_backend.service.QueryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class QueryController {

    private final QueryService queryService;

    public QueryController(QueryService queryService) {
        this.queryService = queryService;
    }

    @PostMapping("/query")
    public String ask(@RequestBody String question) {
        return queryService.askPython(question);
    }
}