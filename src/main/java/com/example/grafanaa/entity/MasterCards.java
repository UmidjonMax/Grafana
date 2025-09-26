package com.example.grafanaa.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class MasterCards {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private Integer allCards;
    private Integer success;

    private LocalDateTime date;
}
