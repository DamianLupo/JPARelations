package com.jpa.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name="equipo")
public class Team {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    @Column(name="nombre")
    private String name;

    @OneToOne(targetEntity = FootballManager.class, cascade = CascadeType.PERSIST )
    @JoinColumn(name ="id_director_tecnico")
    private FootballManager footballManager;

    @OneToMany(targetEntity = Footballer.class, fetch = FetchType.LAZY, mappedBy = "team")
    @JsonManagedReference
    private List<Footballer> footballers;

    @ManyToOne(targetEntity = FootballAsociation.class)
    @JsonBackReference
    @JoinColumn(name = "id_asociacion")
    private FootballAsociation footballAsociation;
    @ManyToMany(targetEntity = FootballCompetition.class, fetch = FetchType.LAZY)
    @JoinTable(
            name = "competiciones_club",
            joinColumns = @JoinColumn(name = "id_equipo"),
            inverseJoinColumns = @JoinColumn(name = "id_competicion_futbol")
    )
    private List<FootballCompetition> competitions;
    //Target entity: entidad con la que se relaciona
    /*Cascade persist: comportamiento en cascada, puedo hacer 2 inserts a la vez
    "" remove: si borro el equipo borra el entrenador
     */
}
