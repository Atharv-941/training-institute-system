package com.training.institute.timetable.service;

import com.training.institute.timetable.dto.EnrollmentDTO;
import com.training.institute.timetable.dto.ModuleDTO;
import com.training.institute.timetable.dto.SlotDTO;
import com.training.institute.timetable.dto.WeeklyScheduleDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TimetableService {

    @Autowired
    private WebClient.Builder webClientBuilder;

    @org.springframework.beans.factory.annotation.Value("${enrollment.service.url:http://localhost:8084/api/enrollments}")
    private String ENROLLMENT_SERVICE_URL;

    @org.springframework.beans.factory.annotation.Value("${course.service.url:http://localhost:8082/api/courses}")
    private String COURSE_SERVICE_URL;

    @org.springframework.beans.factory.annotation.Value("${scheduling.service.url:http://localhost:8083/api/schedules}")
    private String SCHEDULING_SERVICE_URL;

    @org.springframework.beans.factory.annotation.Value("${auth.service.url:http://localhost:8081/api/auth}")
    private String AUTH_SERVICE_URL;

    public List<WeeklyScheduleDTO> getStudentTimetable(Long studentId) {
        WebClient webClient = webClientBuilder.build();

        // 1. Get Enrollments
        List<EnrollmentDTO> enrollments = webClient.get()
                .uri(ENROLLMENT_SERVICE_URL + "/student/" + studentId)
                .retrieve()
                .bodyToFlux(EnrollmentDTO.class)
                .collectList()
                .block();

        if (enrollments == null || enrollments.isEmpty()) {
            return new ArrayList<>();
        }

        // 2. Get Modules for enrolled courses AND Collect Module Info
        List<Long> enrolledModuleIds = new ArrayList<>();
        java.util.Map<Long, String> moduleNames = new java.util.HashMap<>();

        for (EnrollmentDTO enrollment : enrollments) {
            List<ModuleDTO> modules = webClient.get()
                    .uri(COURSE_SERVICE_URL + "/" + enrollment.getCourseId() + "/modules")
                    .retrieve()
                    .bodyToFlux(ModuleDTO.class)
                    .collectList()
                    .block();
            
            if (modules != null) {
                enrolledModuleIds.addAll(modules.stream().map(ModuleDTO::getId).toList());
                modules.forEach(m -> moduleNames.put(m.getId(), m.getName()));
            }
        }

        // 3. Get All Schedules
        List<WeeklyScheduleDTO> allSchedules = webClient.get()
                .uri(SCHEDULING_SERVICE_URL)
                .retrieve()
                .bodyToFlux(WeeklyScheduleDTO.class)
                .collectList()
                .block();

        if (allSchedules == null) {
            return new ArrayList<>();
        }

        // 4. Filter Slots and Enrich
        for (WeeklyScheduleDTO schedule : allSchedules) {
            List<SlotDTO> studentSlots = schedule.getSlots().stream()
                    .filter(slot -> enrolledModuleIds.contains(slot.getModuleId()))
                    .collect(Collectors.toList());
            
            // Enrich with Names
            for (SlotDTO slot : studentSlots) {
                slot.setModuleName(moduleNames.get(slot.getModuleId()));
                
                // Fetch Trainer Name (Optimizable with caching, but simple per-request for now)
                try {
                    com.training.institute.timetable.dto.UserDTO trainer = webClient.get()
                            .uri(AUTH_SERVICE_URL + "/user/" + slot.getTrainerId())
                            .retrieve()
                            .bodyToMono(com.training.institute.timetable.dto.UserDTO.class)
                            .block();
                    if (trainer != null) {
                        slot.setTrainerName(trainer.getUsername());
                    }
                } catch (Exception e) {
                    slot.setTrainerName("Unknown Trainer");
                }
            }

            schedule.setSlots(studentSlots);
        }

        return allSchedules.stream()
                .filter(s -> !s.getSlots().isEmpty())
                .collect(Collectors.toList());
    }
}
