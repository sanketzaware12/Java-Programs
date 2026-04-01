package String;

public class AllString {
	public static void main(String[] args) {

		String s = " Sanket ";
		String s1 = "sanket";
		
		
		

		System.out.println(s.length()); // ya method ne string chi length count keli jate
		

		System.out.println(s.charAt(5)); // dilelya index vrcha character return krte.
		

		System.out.println(s.indexOf('t')); // character first time kuthe adhlte tyachi index return krte.
		

		System.out.println(s.lastIndexOf('k'));// character last time kuth ahe tyachi index return krt
		

		String[] a = s.split("k"); // string cha tukda krt.
		for (String r : a) {
			System.out.println(r);
		}
		

		System.out.println(s.equals(s1)); // donhi string equal ahet ki nhi check krt..
		

		System.out.println(s.equalsIgnoreCase(s1));// uppercase lowercase ignor krt an check krt string same ahe ki
		
													// nhi..

		System.out.println(s.toUpperCase() + " " + " " + s.toLowerCase()); // sgle char capital an small string print krt..

		System.out.println(s.replace('S', 'A')); // String mdhun char replace krt...
		

		System.out.println(s.repeat(3)); // String la repeat krt..
		

		System.out.println(s.contains(s1));// same word dusrya string madhe ahe ka nhi check krt..

		
		System.out.println(s.concat(s1));// eka string la dusri string jodli jate....
		

		System.out.println(s.startsWith("h")); // string h ne start zali ahe ka nhi check krun answer boolean mdhe
												// return krt..
		

		System.out.println(s.endsWith("t")); // String t ne end zali ahe ka te check krt answer boolean mdhe det..
		

		System.out.println(s.compareTo(s1)); // donhi string la aplhabetically check krt donhi mdhe tevdhech aplphabet
												// ahet ka nhi te..
		

		System.out.println(s.isEmpty()); // String empty ahe ki nhi te check krt..
		
	
		

	}

}
