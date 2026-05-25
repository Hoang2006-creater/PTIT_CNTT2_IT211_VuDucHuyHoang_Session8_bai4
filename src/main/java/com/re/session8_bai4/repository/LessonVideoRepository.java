package com.re.session8_bai4.repository;

import com.re.session8_bai4.model.entity.LessonVideo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LessonVideoRepository extends JpaRepository<LessonVideo, Long> {
}