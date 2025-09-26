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
public class NetStat {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String descs;
    private Integer procStat;
    private Integer opStat;
    private Integer timeouts;
}
