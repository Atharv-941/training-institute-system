package com.training.institute.scheduling.repository;

import com.training.institute.scheduling.model.WeeklySchedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScheduleRepository extends JpaRepository<WeeklySchedule, Long> {
    boolean existsByWeekStartDate(java.time.LocalDate weekStartDate);
}
