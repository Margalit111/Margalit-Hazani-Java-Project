package hw_2;

import java.util.Iterator;

public class StringEx {
	
	public static void place(String str, char c) {
		String result = "";
		boolean a = false;
		for (int i = 0; i < str.length() && a == false; i++) {
			if(str.charAt(i)==c) {
				a = true;
				result = str.substring(i,str.length());
			}
		}
		System.out.println("The reuslt is: "+result);
	}
	
	public static String bigStringSearch(String s1,String s2) {
        int[][] bigString = new int[s1.length() + 1][s2.length() + 1];
        int maxLength = 0;
        int endIndex = 0;
        for (int i = 1; i <= s1.length(); i++) {
            for (int j = 1; j <= s2.length(); j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                	bigString[i][j] = bigString[i - 1][j - 1] + 1;
                    if (bigString[i][j] > maxLength) {
                        maxLength = bigString[i][j];
                        endIndex = i;
                    }
                }
            }
        }
        if (maxLength == 0) {
            return "" ;
        }
        return s1.substring(endIndex - maxLength, endIndex);
	}
	
	public static void printLetters(String s1,String s2) {
		if(s1.equalsIgnoreCase(s2)) {
		if(s1.length()>=3)
			System.out.println(s1.toUpperCase().substring(s1.length()-3));
			else
				System.out.println(s1);
		if(s2.length()>=3)
			System.out.println(s2.toUpperCase().substring(s2.length()-3));
			else
				System.out.println(s2.toUpperCase());
		}
		else {
			if(s1.length()>=3)
				System.out.println(s1.toLowerCase().substring(s1.length()-3));
				else
					System.out.println(s1);
			if(s2.length()>=3)
				System.out.println(s2.toLowerCase().substring(s2.length()-3));
				else
					System.out.println(s2.toLowerCase());
		}
	}

	public static void main(java.lang.String[] args) {
		// TODO Auto-generated method stub

	}

}
