package com.training.institute.timetable.controller;

import com.training.institute.timetable.dto.WeeklyScheduleDTO;
import com.training.institute.timetable.service.TimetableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/timetable")

public class TimetableController {

    @Autowired
    private TimetableService timetableService;

    @GetMapping("/student/{studentId}")
    public List<WeeklyScheduleDTO> getStudentTimetable(@PathVariable Long studentId) {
        return timetableService.getStudentTimetable(studentId);
    }
}
