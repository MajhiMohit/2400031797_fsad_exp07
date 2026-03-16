package com.klu.restapiskill_7.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.restapiskill_7.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByTitleContaining(String title);

}