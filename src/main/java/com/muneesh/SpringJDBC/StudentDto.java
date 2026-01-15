package com.muneesh.SpringJDBC;

import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.beans.propertyeditors.StringArrayPropertyEditor;

@Data
public class StudentDto {
    @Id
    private String name;
    private int marks;

}
