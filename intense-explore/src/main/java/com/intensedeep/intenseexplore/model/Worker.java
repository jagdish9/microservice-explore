package com.intensedeep.intenseexplore.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "t_worker")
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Worker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String department;
    private double salary;
}
