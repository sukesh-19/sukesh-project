package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.model.Course;
import com.examly.springapp.service.InstructorService;
import com.examly.springapp.service.CourseService;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

    @Autowired
    private CourseService courseService;

    @PostMapping
    public ResponseEntity<Instructor> addInstructor(@RequestBody Instructor instructor) {
        return new ResponseEntity<>(instructorService.addInstructor(instructor), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Instructor>> getAllInstructors() {
        List<Instructor> list = instructorService.getAllInstructors();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Instructor> getInstructorById(@PathVariable Long id) {
        return ResponseEntity.ok(instructorService.getInstructorById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Instructor> updateInstructor(
            @PathVariable Long id,
            @RequestBody Instructor instructor) {
        return ResponseEntity.ok(instructorService.updateInstructor(id, instructor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable Long id) {
        instructorService.deleteInstructor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Instructor>> getInstructorPage(
            @PathVariable int page,
            @PathVariable int size) {
        return ResponseEntity.ok(instructorService.getAllInstructors(page, size));
    }

    // ✅ DAY 11 API
    @GetMapping("/{id}/courses")
    public ResponseEntity<List<Course>> getCoursesByInstructor(@PathVariable Long id) {
        List<Course> courses = courseService.getCoursesByInstructorId(id);
        if (courses.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(courses);
    }

    // Day 12 – Get instructors by specialization
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<?> getInstructorsBySpecialization(@PathVariable String specialization) {
        List<Instructor> instructors = instructorService.getInstructorsBySpecialization(specialization);
        if (instructors.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No instructors found with specialization: " + specialization);
        }
        return ResponseEntity.ok(instructors);
    }
}
