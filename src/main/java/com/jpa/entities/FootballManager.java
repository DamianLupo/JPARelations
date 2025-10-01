package com.jpa.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name ="director_tecnico")
public class FootballManager {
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
    private Integer age;    //No es buena practica pasar todos al español, pero es para ir familiarizandome
}
