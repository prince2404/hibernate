package com.prince.app;

import com.prince.model.Student;
import com.prince.dao.*;

import java.util.ArrayList;

public class Main {
    public static void main(String args[]){

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(1, "Aarav"));
        students.add(new Student(2, "Vivaan"));
        students.add(new Student(3, "Aditya"));
        students.add(new Student(4, "Vihaan"));
        students.add(new Student(5, "Arjun"));
        students.add(new Student(6, "Reyansh"));
        students.add(new Student(7, "Muhammad"));
        students.add(new Student(8, "Sai"));
        students.add(new Student(9, "Krishna"));
        students.add(new Student(10, "Ishaan"));

        students.add(new Student(11, "Shaurya"));
        students.add(new Student(12, "Atharv"));
        students.add(new Student(13, "Dhruv"));
        students.add(new Student(14, "Kabir"));
        students.add(new Student(15, "Ritvik"));
        students.add(new Student(16, "Ayaan"));
        students.add(new Student(17, "Aryan"));
        students.add(new Student(18, "Om"));
        students.add(new Student(19, "Parth"));
        students.add(new Student(20, "Kian"));

        students.add(new Student(21, "Rohan"));
        students.add(new Student(22, "Laksh"));
        students.add(new Student(23, "Manav"));
        students.add(new Student(24, "Ansh"));
        students.add(new Student(25, "Yash"));
        students.add(new Student(26, "Dev"));
        students.add(new Student(27, "Harsh"));
        students.add(new Student(28, "Arnav"));
        students.add(new Student(29, "Tanmay"));
        students.add(new Student(30, "Pranav"));

        students.add(new Student(31, "Shivam"));
        students.add(new Student(32, "Kartik"));
        students.add(new Student(33, "Samar"));
        students.add(new Student(34, "Aakash"));
        students.add(new Student(35, "Nikhil"));
        students.add(new Student(36, "Rahul"));
        students.add(new Student(37, "Vikram"));
        students.add(new Student(38, "Sameer"));
        students.add(new Student(39, "Rajat"));
        students.add(new Student(40, "Amit"));

        students.add(new Student(41, "Deepak"));
        students.add(new Student(42, "Siddharth"));
        students.add(new Student(43, "Varun"));
        students.add(new Student(44, "Rishabh"));
        students.add(new Student(45, "Gaurav"));
        students.add(new Student(46, "Abhishek"));
        students.add(new Student(47, "Mayank"));
        students.add(new Student(48, "Neeraj"));
        students.add(new Student(49, "Tushar"));
        students.add(new Student(50, "Piyush"));

        students.add(new Student(51, "Aniket"));
        students.add(new Student(52, "Chirag"));
        students.add(new Student(53, "Kunal"));
        students.add(new Student(54, "Hemant"));
        students.add(new Student(55, "Ravindra"));
        students.add(new Student(56, "Sandeep"));
        students.add(new Student(57, "Vishal"));
        students.add(new Student(58, "Rakesh"));
        students.add(new Student(59, "Lokesh"));
        students.add(new Student(60, "Sahil"));


        StudentDao dao = new StudentDaoImpl();
        dao.saveAll(students);


//        Student s = dao.findById(112);
//        System.out.println(s.getName());
    }
}
