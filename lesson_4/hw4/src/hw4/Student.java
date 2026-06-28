package hw4;

import java.util.ArrayList;
import java.util.Collections;


public class Student implements Comparable<Student>{
	
	public String id;
	public String name;
	public double age;
	public double avargeGrades;
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getAge() {
		return age;
	}
	public void setAge(double age) {
		this.age = age;
	}
	public double getAvargeGrades() {
		return avargeGrades;
	}
	public void setAvargeGrades(double avargeGrades) {
		this.avargeGrades = avargeGrades;
	}
	public Student(String id, String name, double age, double avargeGrades) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.avargeGrades = avargeGrades;
	}
	@Override
	public int compareTo(Student other) {
		int thisId=Integer.parseInt(this.id.substring(1));
		int otherId=Integer.parseInt(other.id.substring(1));
	return Integer.compare(otherId,thisId);
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", age=" + age + ", avargeGrades=" + avargeGrades + "]";
	}
	


}
