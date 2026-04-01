package String;

import java.util.Scanner;

public class StringPalindrome {



	public static void main(String[] args) {
		
		
/*
		String str = "madam";
		String rev = "";

		for (int i = str.length() - 1; i >= 0; i--) {

			rev = rev + str.charAt(i);
			
		}
		
		if (str.equals(rev)) {
			System.out.println("is palindrome");

		} else {
			System.out.println("is not palindrome");

		}
		
*/
		
		
		
	//using user input...
		
	Scanner	 sc = new Scanner(System.in);
	System.out.println("Enter your string :");
		String s = sc.next();
		
		String cln = "";
		
		for (int i=s.length()-1 ; i>=0;i--) {
			
			cln +=s.charAt(i);
		}
		if(s.equals(cln)) {
			System.out.println(" Your String is Palindrome :-  " + cln);
			
		}else {
		System.out.println("Your String is not Palindrome :-  "+ cln);	
		}
		
		
		
		
		
			
	}

}
