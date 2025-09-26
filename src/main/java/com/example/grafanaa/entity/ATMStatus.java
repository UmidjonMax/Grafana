package com.example.grafanaa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class ATMStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private Integer open;
    private Integer closedCommsProblem;
    private Integer closedByATNDTN;
    private Integer closedInSoft;
    private Integer closedInSupMode;
    private Integer closedOffline;
    private Integer closedAndLocked;
    private Integer closed;
}
