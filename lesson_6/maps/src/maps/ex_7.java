package maps;

//import java.util.HashMap;
import java.util.Scanner;
import java.util.TreeMap;



public class ex_7 {

	public static void main(String[] args) {
		Scanner in =new Scanner(System.in);
		TreeMap<Character,Integer> t= new TreeMap<>();
		char c='א';
		String s;
		for (int i = 1; i <10; i++) {
				t.put(c, i);
				c++;}
		for (int i = 1; i <10; i++) {
			if(c=='ם'||c=='ן'||c=='ץ'||c=='ף'||c=='ך') {
				t.put(c, i*10);
				c++;
				i--;}
			else {
			t.put(c, i*10);
			c++;}}
		for (int i = 1; i <5; i++) {
			if(c=='ם'||c=='ן'||c=='ץ'||c=='ף'||c=='ך') {
				t.put(c, i*10);
				c++;
				i--;
			}
			else {
			t.put(c, i*100);
			c++;}}
		System.out.println(t);
		System.out.println("input string");
		s=in.next();
		int sum=0;
		for (int i = 0; i < s.length(); i++) {
			char a=s.charAt(i);
			sum+=t.get(a);
		}
		System.out.println(sum);
	}}


