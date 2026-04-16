package com.training.institute.timetable.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class WeeklyScheduleDTO {
    private Long id;
    private LocalDate weekStartDate;
    private List<SlotDTO> slots;
}
