package hw4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.HashSet;
import java.util.Set;

public class ex6 {

	public static void main(String[] args) {
		ArrayList<String>list=new ArrayList<String>();
		list.add("a");
		list.add("b");
		list.add("c");
		ArrayList<String>list2=new ArrayList<String>();
		list2.add("d");
		list2.add("e");
		ArrayList<String>list3=new ArrayList<String>();
		for(String s:list) {
			if(!list2.contains(s)) {
				list3.add(s);
			}
		}
		Collections.reverse(list3);
		 System.out.println(list3); 
	}
public static int getUniqeChars(String s) {
	Set <Character> uniqueChars =new HashSet<>();
	StringBuilder result=new StringBuilder();
	for(char c :s.toCharArray()) {
		if(uniqueChars.contains(c)) {
			uniqueChars.add(c);
			result.append(c);
	}
		
	}
	return result.length();
}
}
