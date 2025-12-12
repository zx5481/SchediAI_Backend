package com.schediai.schediai_backend.service;

import com.schediai.schediai_backend.util.PythonClient;
import org.springframework.stereotype.Service;

@Service
public class QueryService {

    private final PythonClient pythonClient;

    public QueryService(PythonClient pythonClient) {
        this.pythonClient = pythonClient;
    }

    public String askPython(String question) {
        return pythonClient.sendQuery(question);
    }
}