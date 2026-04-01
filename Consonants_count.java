package String;

public class Consonants_count {
public static void main(String[] args) {
	String s = "sanket zaware";
	int consonant=0;
 for (int i = 0; i < s.length(); i++) {
	 char ch=s.charAt(i);
	 
	 if(ch>='a' && ch<='z' && !(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')) {
		 consonant++;
		 System.out.println(ch);
	 }
	
}
System.out.println(consonant); 



//=========================================================================================

//Vowels..

String Vowels="AEIOUaeiou";
for (int k = 0; k < s.length(); k++) {
	for (int l = 0; l < Vowels.length(); l++) {
		if(s.charAt(k)==Vowels.charAt(l)) {
			System.out.println(s.charAt(k));
		}	
  }
} 
}
}
