package com.training.institute.enrollment.controller;

import com.training.institute.enrollment.dto.BulkEnrollmentRequest;
import com.training.institute.enrollment.model.Enrollment;
import com.training.institute.enrollment.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")

public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    @PostMapping
    public Enrollment enroll(@RequestBody Enrollment enrollment) {
        return enrollmentService.enrollStudent(enrollment);
    }

    @PostMapping("/bulk")
    public List<Enrollment> bulkEnroll(@RequestBody BulkEnrollmentRequest request) {
        return enrollmentService.bulkEnroll(request);
    }

    @GetMapping("/student/{studentId}")
    public List<Enrollment> getStudentEnrollments(@PathVariable Long studentId) {
        return enrollmentService.getEnrollmentsForStudent(studentId);
    }
}
