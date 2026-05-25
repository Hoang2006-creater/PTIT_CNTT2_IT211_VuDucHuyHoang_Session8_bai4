package com.re.session8_bai4.service;

import com.re.session8_bai4.exception.AccessDeniedException;
import com.re.session8_bai4.exception.ResourceNotFoundException;
import com.re.session8_bai4.model.entity.LessonVideo;
import com.re.session8_bai4.repository.LessonVideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LessonService {

    private final LessonVideoRepository lessonRepository;
    // Giả lập service kiểm tra quyền sở hữu khóa học
    private final PurchaseService purchaseService;

    public String watchLesson(Long lessonId, String username) {
        LessonVideo lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Video bài giảng không tồn tại trên hệ thống."));
        if (!lesson.getIsFree()) {
            boolean hasPurchased = purchaseService.checkUserPurchasedCourse(username, lesson.getCourseId());
            if (!hasPurchased) {
                throw new AccessDeniedException("Bạn chưa mua khóa học chứa bài giảng này.");
            }
        }

        return lesson.getVideoUrl();
    }
}