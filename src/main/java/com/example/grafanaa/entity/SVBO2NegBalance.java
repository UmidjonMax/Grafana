package com.example.grafanaa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class SVBO2NegBalance {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private Integer max;
    private Integer sum;
    private Integer today;

    private LocalDate date;
}
