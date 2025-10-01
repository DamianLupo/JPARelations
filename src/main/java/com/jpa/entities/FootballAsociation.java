package com.jpa.entities;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table (name = "asociacion_futbol")
public class FootballAsociation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre")
    private String name;
    @Column(name = "pais")
    private String country;
    @Column(name="presidente")
    private String president;
    @OneToMany(targetEntity = Team.class, fetch = FetchType.LAZY, mappedBy = "footballAsociation")
    @JsonManagedReference
    private List<Team> teams;
}
