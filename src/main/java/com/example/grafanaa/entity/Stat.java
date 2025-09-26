package com.example.grafanaa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Stat {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private Integer num;
    private Integer num2;
    private LocalDateTime date;
}
