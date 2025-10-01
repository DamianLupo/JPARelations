package com.jpa.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name="futbolistas")
public class Footballer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="nombre")
    private String name;
    @Column(name="apellido")
    private String lastName;
    @Column(name="nacionalidad")
    private String nationality;
    @Column(name="edad")
    private Integer age;
    @Column(name="posicion")
    private String position;

    @ManyToOne(targetEntity = Team.class)
    @JsonBackReference
    @JoinColumn(name = "id_equipo")
    private Team team;
}
