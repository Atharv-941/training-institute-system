package com.training.institute.enrollment.service;

import com.training.institute.enrollment.dto.BulkEnrollmentRequest;
import com.training.institute.enrollment.model.Enrollment;
import com.training.institute.enrollment.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public Enrollment enrollStudent(Enrollment enrollment) {
        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> bulkEnroll(BulkEnrollmentRequest request) {
        List<Enrollment> enrollments = new ArrayList<>();
        for (Long studentId : request.getStudentIds()) {
            Enrollment enrollment = new Enrollment();
            enrollment.setStudentId(studentId);
            enrollment.setCourseId(request.getCourseId());
            enrollments.add(enrollment);
        }
        return enrollmentRepository.saveAll(enrollments);
    }

    public List<Enrollment> getEnrollmentsForStudent(Long studentId) {
        return enrollmentRepository.findByStudentId(studentId);
    }
}
