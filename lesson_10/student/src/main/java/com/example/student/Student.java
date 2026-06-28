package com.example.student;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Student {
@Id
private string id;
private string name;
private int grade;
public Student() {}
public Student(String id, String name, int grade) {
    this.id = id;
    this.name = name;
    this.grade = grade;
}
public String getId() {
    return id;
}
public String getName() {
    return name;
}
public int getGrade() {
    return grade;
}
public void setId(String id) {
    this.id = id;
}
public void setName(String name) {
    this.name = name;
}
public void setGrade(int grade) {
    this.grade = grade;
}
}