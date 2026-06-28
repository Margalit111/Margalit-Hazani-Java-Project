package hw4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ex2 {

	    public static void main(String[] args) {
	    	ArrayList<Student> list=new ArrayList<>();
	    	list.add(new Student("329338792","Mali",19,97));
	    	list.add(new Student("329338800","Hila",20,91));
	    	list.add(new Student("329334455","Noa",21,88));
	    	Collections.sort(list);
	    	
	    	for(Student s : list)
	    		System.out.println(s);
	    }
	}


