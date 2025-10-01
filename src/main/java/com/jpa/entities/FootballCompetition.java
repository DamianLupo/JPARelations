package com.jpa.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name="competicion_futbol")
public class FootballCompetition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre", unique = true)
    private String name;
    @Column(name = "premio" , length = 10 , nullable = false)
    private Integer cuantityPrice;
    @Column(name = "fecha_inicio")
    private LocalDate startDate;
    @Column(name = "fecha_final")
    private LocalDate endDate;
    @ManyToMany(targetEntity = Team.class, fetch = FetchType.LAZY, mappedBy = "competitions")
    private List<Team> teams;
}
