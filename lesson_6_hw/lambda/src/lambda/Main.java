package lambda;

import java.util.ArrayList; // הוספנו את זה
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {

    

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>(Arrays.asList(
            new Student("אבי", "123456789", 20, 95),
            new Student("בני", "987654321", 15, 70),
            new Student("גדי", "123666666", 19, 97),
            new Student("דני", "987655555", 17, 100),
            new Student("הני", "123454444", 18, 95),
            new Student("ורד", "987654333", 17, 80)
        ));

        // סעיף 1
        List<Student> clever = students.stream().filter(s -> s.getAverage() >= 90).toList();
        
        // סעיף 2
        List<Student> startWithB = students.stream().filter(s -> s.getName().toLowerCase().startsWith("b")).toList();
        
        // סעיף 3
        boolean flag = students.stream().allMatch(s -> s.getAge() >= 12 && s.getAge() <= 18);
        if (flag) System.out.println("yes");

        // סעיף 4
        List<String> lowGrades = students.stream().filter(s -> s.getAverage() < 70).map(Student::getId).toList();

        // סעיף 5
        students.forEach(s -> {
            s.setAge(s.getAge() + 1);
            s.setAverage(s.getAverage() + 5);
        });

        // סעיף 6 
        students.sort(Student::compareByName);

        // סעיף 7
        students.sort(Comparator.comparing((Student s) -> s.getName().charAt(2))
                .thenComparing(Student::getId));

        // סעיף 8
        long cleverUnder15 = clever.stream().filter(c -> c.getAge() < 15).count();
        System.out.println(cleverUnder15);

        // סעיף 9
        List<String> special = students.stream()
                .filter(s -> s.getName().startsWith("A"))
                .filter(s -> s.getId().contains("9"))
                .map(Student::getName)
                .toList();
    }
}