package com.re.session8_bai4.controller;

import com.re.session8_bai4.service.LessonService;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
@Validated
public class LessonController {

    private final LessonService lessonService;

    @GetMapping("/watch")
    public ResponseEntity<Map<String, String>> watchLesson(
            @RequestHeader("X-User") String username,
            @RequestParam("lessonId") @Min(value = 1, message = "ID bài giảng phải lớn hơn 0") Long lessonId) {

        String videoUrl = lessonService.watchLesson(lessonId, username);

        Map<String, String> response = new HashMap<>();
        response.put("videoUrl", videoUrl);
        return ResponseEntity.ok(response);
    }
}