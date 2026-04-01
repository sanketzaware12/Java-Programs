package String;

public class Ignorecase {
public static void main(String[] args) {
	
	
	String s1 = "SANKET";
	// capital small letters ignore krt string same ahe ka ny tevdhch check krt fkt...
    String s2 = "sanket";
    String s3 = "Ajay";

    boolean result = s1.equalsIgnoreCase(s2); //true
    boolean result1 = s2.equalsIgnoreCase(s3);// false

    System.out.println(result); 
    
    System.out.println(result1);
}
}
