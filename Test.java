package String;

import java.util.Iterator;

public class Test {
	public static void main(String[] args) {

		/*
		 * String s = "Sushil Deshmukh";
		 * 
		 * String[] a = s.split(" ");
		 * 
		 * String j = a[0]; String p = a[1];
		 * 
		 * for (int i = 0; i < j.length(); i++) { System.out.print(j.charAt(i)); }
		 * 
		 * System.out.println();
		 * 
		 * for (int j1 = p.length()-1; j1 >=0; j1--) { System.out.print(p.charAt(j1));
		 * 
		 * }
		 * 
		 */

//===========================================================================		

		/*
		 * 
		 * String s = "Sanket"; System.out.println(s.substring(1,1));// 1 = start point
		 * 4 = end point //ya points chya mdhle character pn print ny hot.
		 * 
		 * 
		 */
//=============================================================================

		/*
		 * String a = "ja"; // string same ahe ka ny te check krta hain 
		 * String b = "va";
		 * String c = a + b; System.out.println("java" == c);
		 * 
		 */

//==============================================================================

		/*
		 * String s = "Sushil Deshmukh"; 
		 * String[] a = s.split(" ");
		 * 
		 * // string la split kel mhnje string cha tukda kela
		 * 
		 *  for(String r : a) {
		 * System.out.println(r);
		 * 
		 * }
		 * 
		 */
//===============================================================================
		/*
		 * 
		 * String s = " D!i$w%a*L#i";
		 * 
		 * // remove special characters.
		 * 
		 * String cln = "";
		 * 
		 * for (int i = 0; i <s.length(); i++) { 
		 * char ch = s.charAt(i); 
		 * if(ch>='A' && ch<='Z' || ch>='a'&& ch<='z' || ch>='0' && ch<='9') {
		 * 
		 * cln= cln+ch+" ";
		 * 
		 *  }
		 * 
		 * }
		 * 
		 * System.out.println(cln);
		 * 
		 */

//=================================================================================

		/*
		 * 
		 * 
		 * String str = "sanket ajay vitthal apeksha nikita";
		 * 
		 * String [] s = str.split(" ");
		 * 
		 * String s1 = s[0]; String s2 = s[1]; String s3 = s[2]; String s4 = s[3];
		 * String s5 = s[4];
		 * 
		 * for (int i = 0; i < s1.length(); i++) { System.out.print(s1.charAt(i)); }
		 * 
		 * 
		 * System.out.println();
		 * 
		 * for (int i = s2.length()-1; i >=0; i--) { System.out.print(s2.charAt(i)); }
		 * 
		 * System.out.println();
		 * 
		 * 
		 * for (int i = 0; i < s3.length(); i++) { System.out.print(s3.charAt(i)); }
		 * 
		 * System.out.println();
		 * 
		 * for (int i = s4.length()-1; i >=0; i--) { System.out.print(s4.charAt(i)); }
		 * 
		 * System.out.println();
		 * 
		 * 
		 * for (int i = 0; i < s5.length(); i++) { System.out.print(s5.charAt(i));
		 * 
		 * }
		 * 
		 */

//==============================================================================

// All special characters swap in front...		

		/*
		 * String s = "#fujrb$b3Ceuj5t#$%@mgfenhgre@r$#435#@fefiger/4t43%&";
		 * 
		 * String special = ""; String letter = ""; String n ="";
		 * 
		 * for (int i = 0; i < s.length(); i++) {
		 * 
		 * char ch = s.charAt(i);
		 * 
		 * if (ch >= 'A' && ch <= 'Z' || ch >= 'a' && ch <= 'z' || ch >= '0' && ch <=
		 * '9') {
		 * 
		 * letter = letter + ch; } else {
		 * 
		 * special += ch; }
		 * 
		 * }
		 * 
		 * n = special + letter;
		 * 
		 * System.out.println(n);
		 * 
		 */

//=============================================================================================		

		
		 
		  // num chi sum string mdhlya....
		 /* 
		  
		  String s ="Sa23nk73ryuf782r37d7e7322et32";
		  int n = 0;
		  for (int i = 0; i < s.length(); i++) { 
		  char ch = s.charAt(i); 
		  if(ch>='0' && ch<='9') {
		   n = n+(ch-48);   // 48 is 0 char value of unicode chart.. 
		  }
		  } 
		  System.out.println(n);
	     
		*/
//=============================================================================================		
         // Occurance of characters 
 
 /*
 
		String s = "Hello Skillio";

		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			boolean flag = false;

			for (int j =0; j < i; j++) {
				if (s.charAt(j) == ch) {
					flag = true;
					break;

				}

			}
			if (flag) {
				continue;
			}
			int count = 0;
			for (int k = 0; k < s.length(); k++) {
				if (ch == s.charAt(k)) {
					count++;

				}

			}
			System.out.println(ch + " " + count);

		}

	
		
//========================================================================================
		
	
		
		StringBuffer str =new StringBuffer("Sanket");
		
		StringBuffer str1=new StringBuffer("Sanket");
		
		if(str.toString().equals(str1.toString())) {
			
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
	
		
		
//======================================================================================================================		
		
		
		String s = "My name is sanket";
		
	String a [] = s.split(" ");
	
	String  p = a[0];
	String  q = a[1];
	String  r = a[2];
	String  t = a[3];
		
	System.out.print(p+" ");
	
	
	for(int i = q.length()-1;i>=0;i--) {
		System.out.print(q.charAt(i));
	}
	
	
	System.out.print(" "+ r+" ");
		
	for(int i = t.length()-1;i>=0;i--) {
		System.out.print(t.charAt(i));
	}
	
	*/

	//=============================================================================================================
		
		
		
		
		
		
       
	}
}
