package hw5;

public class Student {
public String name;
public int age;
public int grade;
public String city;
public Student(String name, int age, int grade, String city) {
	super();
	this.name = name;
	this.age = age;
	this.grade = grade;
	this.city = city;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public int getAge() {
	return age;
}
public void setAge(int age) {
	this.age = age;
}
public int getGrade() {
	return grade;
}
public void setGrade(int grade) {
	this.grade = grade;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
}
