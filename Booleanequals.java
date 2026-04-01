package String;

public class Booleanequals {
	public static void main(String[] args) {
		
		
		String s1 = "Sanket";
        String s2 = "Sanket";
        String s3 = "Ajay";
        String s4 ="ajay";
        
        
        System.out.println(s1.equals(s2));  // true...
        
        // ye aise method hain jo check krti hain ki string equals hain ya nhi..
        
        System.out.println(s1.equals(s3)); // false...
        
        System.out.println(s4.equals(s3)); // true...
        
		
	}

}
