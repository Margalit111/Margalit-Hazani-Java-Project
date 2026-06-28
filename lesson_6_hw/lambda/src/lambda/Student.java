package lambda;


public class Student {
    private String name;
    private String id;
    private int age;
    private double average;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public double getAverage() {
		return average;
	}
	public void setAverage(double average) {
		this.average = average;
	}
	public Student(String name, String id, int age, double average) {
		super();
		this.name = name;
		this.id = id;
		this.age = age;
		this.average = average;
	}
	public static int compareByName(Student s1,Student s2) {
		return s1.getName().compareTo(s2.getName());
	}
    
}
