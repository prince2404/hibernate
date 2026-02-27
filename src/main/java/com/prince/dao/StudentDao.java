package com.prince.dao;

import com.prince.model.Student;

import java.util.ArrayList;

public interface StudentDao {
    void saveAll(ArrayList<Student> students);
    Student findById(int rollno);
}
