package com.training.institute.scheduling.controller;

import com.training.institute.scheduling.model.Slot;
import com.training.institute.scheduling.model.WeeklySchedule;
import com.training.institute.scheduling.service.SchedulingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedules")

public class SchedulingController {

    @Autowired
    private SchedulingService schedulingService;

    @PostMapping
    public WeeklySchedule createSchedule(@RequestBody WeeklySchedule schedule) {
        return schedulingService.createSchedule(schedule);
    }

    @GetMapping
    public List<WeeklySchedule> getAllSchedules() {
        return schedulingService.getAllSchedules();
    }

    @GetMapping("/{id}")
    public WeeklySchedule getSchedule(@PathVariable Long id) {
        return schedulingService.getSchedule(id);
    }

    @PostMapping("/{id}/slots")
    public Slot addSlot(@PathVariable Long id, @RequestBody Slot slot) {
        return schedulingService.addSlot(id, slot);
    }
}
