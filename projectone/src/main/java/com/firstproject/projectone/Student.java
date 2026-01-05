package com.firstproject.projectone;


import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.sql.Date;

@Entity
@Data
@Table(name = "students")
@Getter
@Setter
public class Student {

    @Id
    @Column(name="id")
    private int id;


    @Column(name="mark")
    private int mark;


    @Column(name="name")
    private String name;

    @Column(nullable = false)
    private String email;


    @Lob
    @Transient
    private  String about;





}
