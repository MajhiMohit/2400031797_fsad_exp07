package com.klu.restapiskill_7.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.restapiskill_7.entity.Course;
import com.klu.restapiskill_7.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService service;

    // GET ALL COURSES
    @GetMapping
    public ResponseEntity<?> getAllCourses(){
        List<Course> list = service.getAllCourses();
        return ResponseEntity.ok(list);
    }

    // GET COURSE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourse(@PathVariable Long id){

        Course course = service.getCourseById(id);

        if(course == null){
            return ResponseEntity.status(404)
                    .body("Course not found");
        }

        return ResponseEntity.ok(course);
    }

    // CREATE COURSE
    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course){

        if(course.getTitle() == null || course.getFee() <= 0){
            return ResponseEntity.badRequest()
                    .body("Invalid course data");
        }

        service.addCourse(course);

        return ResponseEntity.status(201)
                .body("Course created successfully");
    }

    // UPDATE COURSE
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable Long id,
                                          @RequestBody Course course){

        Course updated = service.updateCourse(id, course);

        if(updated == null){
            return ResponseEntity.status(404)
                    .body("Course not found");
        }

        return ResponseEntity.ok("Course updated successfully");
    }

    // DELETE COURSE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id){

        boolean deleted = service.deleteCourse(id);

        if(!deleted){
            return ResponseEntity.status(404)
                    .body("Course not found");
        }

        return ResponseEntity.ok("Course deleted successfully");
    }

    // SEARCH COURSE
    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchCourse(@PathVariable String title){

        List<Course> result = service.searchCourse(title);

        if(result.isEmpty()){
            return ResponseEntity.status(404)
                    .body("No courses found");
        }

        return ResponseEntity.ok(result);
    }
}