package com.schediai.schediai_backend.service;

import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class DocsService {

    private final String docsPath = "src/main/resources/docs/";

    public String readDoc(String date) {
        try {
            Path path = Paths.get(docsPath + date + ".md");
            if (!Files.exists(path)) {
                return "문서를 찾을 수 없습니다: " + date;
            }
            return Files.readString(path);
        } catch (IOException e) {
            return "문서 읽기 오류: " + e.getMessage();
        }
    }
}