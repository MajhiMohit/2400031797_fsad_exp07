package com.klu.restapiskill_7.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klu.restapiskill_7.entity.Course;
import com.klu.restapiskill_7.repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository repo;

    public List<Course> getAllCourses(){
        return repo.findAll();
    }

    public Course getCourseById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Course addCourse(Course course){
        return repo.save(course);
    }

    public Course updateCourse(Long id, Course course){

        Course existing = repo.findById(id).orElse(null);

        if(existing != null){
            existing.setTitle(course.getTitle());
            existing.setDuration(course.getDuration());
            existing.setFee(course.getFee());

            return repo.save(existing);
        }

        return null;
    }

    public boolean deleteCourse(Long id){

        if(repo.existsById(id)){
            repo.deleteById(id);
            return true;
        }

        return false;
    }

    public List<Course> searchCourse(String title){
        return repo.findByTitleContaining(title);
    }
}