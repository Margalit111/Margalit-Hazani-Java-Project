package maps;

import java.util.HashMap;
import java.util.Scanner;



public class ex_7 {

	public static void main(String[] args) {
		Scanner in =new Scanner(System.in);
		HashMap<Character,Integer> h= new HashMap<>();
		char c='א';
		String s;
		for (int i = 1; i <10; i++) {
				h.put(c, i);
				c++;}
		for (int i = 1; i <10; i++) {
			if(c=='ם'||c=='ן'||c=='ץ'||c=='ף'||c=='ך') {
				h.put(c, i*10);
				c++;
				i--;}
			else {
			h.put(c, i*10);
			c++;}}
		for (int i = 1; i <5; i++) {
			if(c=='ם'||c=='ן'||c=='ץ'||c=='ף'||c=='ך') {
				h.put(c, i*10);
				c++;
				i--;
			}
			else {
			h.put(c, i*100);
			c++;}}
//		System.out.println(h);
		System.out.println("input string");
		s=in.next();
		int sum=0;
		for (int i = 0; i < s.length(); i++) {
			char a=s.charAt(i);
			sum+=h.get(a);
		}
		System.out.println(sum);
	}}


