package com.example.demo;

import java.time.LocalDate;
import java.time.LocalDateTime;


public record Registration(String userName, int count, LocalDateTime start, LocalDate end) {


}