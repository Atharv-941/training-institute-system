package com.training.institute.enrollment.dto;

import lombok.Data;
import java.util.List;

@Data
public class BulkEnrollmentRequest {
    private List<Long> studentIds;
    private Long courseId;
}
