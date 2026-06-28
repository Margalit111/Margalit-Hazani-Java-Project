package hw5;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ex1 {

	public static void main(String[] args) {
		//1
	//(s-> System.out.println(s.toUpperCase() ) );
		//run(new MyInterface {
			//public static void run(MyInterface m) {
			    //m.doAction("Java");
			   // })}
		//2
		List<Student> s=new ArrayList<>();
		s.add(new Student ("Ruth",6, 2, "Jerusalem"));
		s.add(new Student ("Rina",16, 10, "Elad"));
		s.add(new Student ("Rachel",8, 2, "Haifa"));
		s.add(new Student ("Renana",14, 8, "Jerusalem"));
		
		s.sort((a,b)->a.getName().compareTo(b.getName()));
		s.sort((a,b)->Integer.compare(a.getAge(),b.getAge()));
		s.sort(Comparator.comparing((Student a) -> a.getName())
                .thenComparing((Student a) -> a.getCity()));
		List<Integer>grades=s.stream().map(a->a.getGrade()).filter(a->a>60).distinct().toList();
	s.forEach(st->st.setGrade(st.getGrade()+10));
	long count=s.stream().filter(st->st.getGrade()>56).count();
	boolean succeedInTest=true;
	if(count!=0)
		succeedInTest=false;
	boolean got100=s.stream().anyMatch(st->st.getGrade()==100);
	List<String> best=s.stream().filter(st->st.getCity().equals("Jerusalem")).filter(st->st.getAge()>=14&&st.getAge()<=18).filter(st->st.getGrade()>70).map(st->st.getName()).sorted().toList();
	}

}
