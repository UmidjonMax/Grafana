package com.example.grafanaa.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Transactions {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private Integer allTransactions;
    private Integer failedTransactions;
    @Column(columnDefinition = "timestamptz")
    private LocalDateTime date;
}
