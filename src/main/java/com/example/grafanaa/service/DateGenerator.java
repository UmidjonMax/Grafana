package com.example.grafanaa.service;

import java.time.LocalDateTime;

public class DateGenerator {
//    private static LocalDateTime baseTime = LocalDateTime.now().minusHours(6);

    public static LocalDateTime getNextDateTime() {
//        LocalDateTime current = baseTime;
//        baseTime = baseTime.plusMinutes(5);
//        return current;
        return LocalDateTime.now();
    }
}