package com.examly.springapp.controller;

import com.examly.springapp.model.Course;
import com.examly.springapp.service.CourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // Add Course
    @PostMapping
    public ResponseEntity<Course> addCourse(@RequestBody Course course) {
        return new ResponseEntity<>(
                courseService.saveCourse(course),
                HttpStatus.CREATED
        );
    }

    // Get All Courses
    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        if (courses.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(courses, HttpStatus.OK);
    }

    // Get Course By ID
    @GetMapping("/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id)
                .map(course -> new ResponseEntity<>(course, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Update Course
    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(
            @PathVariable Long id,
            @RequestBody Course course) {

        return new ResponseEntity<>(
                courseService.updateCourse(id, course),
                HttpStatus.OK
        );
    }
     
    // Day 11 – Get courses by instructor
@GetMapping("/instructor/{id}")
public ResponseEntity<List<Course>> getCoursesByInstructor(@PathVariable Long id) {
    return ResponseEntity.ok(courseService.getCoursesByInstructorId(id));
}

// Day 12 – Get courses by level
@GetMapping("/level/{level}")
public ResponseEntity<?> getCoursesByLevel(@PathVariable String level) {
    List<Course> courses = courseService.getCoursesByLevel(level);
    if (courses.isEmpty()) {
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No courses found at level: " + level);
    }
    return ResponseEntity.ok(courses);
}

}
