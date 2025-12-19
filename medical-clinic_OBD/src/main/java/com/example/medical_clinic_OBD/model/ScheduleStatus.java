package com.example.medical_clinic_OBD.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Schedule_status")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ScheduleStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "code", nullable = false, unique = true, length = 255)
    private String code;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    // Связи
    @OneToMany(mappedBy = "status", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Schedule> schedules = new ArrayList<>();
}

