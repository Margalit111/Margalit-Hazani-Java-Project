package hw4;

import java.util.TreeSet;

public class School {
public String name;
public TreeSet<Student> allStudents;

public School(String name) {
    this.name = name;
    this.allStudents = new TreeSet<>();
}

public String getName() {
	return name;
}

public TreeSet<Student> getAllStudents() {
	return allStudents;
}
public boolean addStudent(Student s) {
	return allStudents.add(s);
}
public void setAllStudents(TreeSet<Student> allStudents) {
	this.allStudents = allStudents;
}
public void add(Student student) {
	allStudents.add(student);
}
public void remove(Student student) {
	allStudents.remove(student);
}
public int getNumberOfStudents() {
	return allStudents.size();
}
}
