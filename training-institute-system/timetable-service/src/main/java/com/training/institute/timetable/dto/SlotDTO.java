package com.training.institute.timetable.dto;

import lombok.Data;

@Data
public class SlotDTO {
    private Long id;
    private String dayOfWeek;
    private String startTime;
    private String endTime;
    private Long moduleId;
    private Long trainerId;
    private String moduleName;
    private String trainerName;
}
