package com.examly.springapp.service;

import com.examly.springapp.model.Course;
import java.util.List;
import java.util.Optional;

public interface CourseService {

    Course saveCourse(Course course);

    List<Course> getAllCourses();
    
    List<Course> getCoursesByInstructorId(Long instructorId);

    List<Course> getCoursesByLevel(String level);

    Optional<Course> getCourseById(Long courseId);

    Course updateCourse(Long courseId, Course course);
}
