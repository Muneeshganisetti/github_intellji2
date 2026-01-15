package com.muneesh.SpringJDBC.model;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.RequiredArgsConstructor;
@Entity
@Data
@RequiredArgsConstructor
public class Student {
    private int rollNo;
    private String Name;
    private int marks;
}