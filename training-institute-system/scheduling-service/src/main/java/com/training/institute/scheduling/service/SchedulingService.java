package com.training.institute.scheduling.service;

import com.training.institute.scheduling.model.Slot;
import com.training.institute.scheduling.model.WeeklySchedule;
import com.training.institute.scheduling.repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SchedulingService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    public WeeklySchedule createSchedule(WeeklySchedule schedule) {
        // Prevent duplicate schedules for the same week
        if (scheduleRepository.existsByWeekStartDate(schedule.getWeekStartDate())) {
            throw new IllegalArgumentException("A schedule for this week already exists.");
        }

        // Auto-fill slots if none exist (SRS Requirement: FR-Admin-03)
        if (schedule.getSlots() == null || schedule.getSlots().isEmpty()) {
            java.time.LocalDate startDate = schedule.getWeekStartDate();
            java.time.LocalTime[] startTimes = {
                    java.time.LocalTime.of(8, 0),
                    java.time.LocalTime.of(11, 0),
                    java.time.LocalTime.of(14, 0),
                    java.time.LocalTime.of(17, 0)
            };

            for (int i = 0; i < 7; i++) {
                java.time.LocalDate currentDate = startDate.plusDays(i);
                java.time.DayOfWeek dayOfWeek = currentDate.getDayOfWeek();

                for (java.time.LocalTime startTime : startTimes) {
                    Slot slot = new Slot();
                    slot.setDayOfWeek(dayOfWeek.toString());
                    slot.setStartTime(startTime.toString());
                    slot.setEndTime(startTime.plusHours(3).toString());
                    slot.setSchedule(schedule);
                    schedule.getSlots().add(slot);
                }
            }
        }
        return scheduleRepository.save(schedule);
    }

    public WeeklySchedule getSchedule(Long id) {
        return scheduleRepository.findById(id).orElseThrow(() -> new RuntimeException("Schedule not found"));
    }

    public List<WeeklySchedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    public Slot addSlot(Long scheduleId, Slot slot) {
        WeeklySchedule schedule = getSchedule(scheduleId);
        slot.setSchedule(schedule);
        schedule.getSlots().add(slot);
        scheduleRepository.save(schedule);
        return slot;
    }
}
