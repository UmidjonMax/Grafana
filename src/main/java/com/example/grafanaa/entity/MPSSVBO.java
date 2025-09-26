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
public class MPSSVBO {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private Integer num1;
    private Integer num2;
    private Integer num3;

    private LocalDateTime date;

}
