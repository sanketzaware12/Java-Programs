package String;

public class Garbadgecolletor {

	// yachya value scp mdhe store hotat an ref var heap mdhe
	public static void main(String[] args) {
		String s = new String ("hello");
		s= new String("java");
	  // These string stores in heap memory..
	 // he SCP mdhe store ny hot..
	// heap memory main garbage collector hota hain jo purani value ko delete krta hain jisk
		// koi reference nhi hota.
   //
		System.out.println(s);
		
		
		
		// yachya value scp mdhe store hotat an ref var heap mdhe
		String a = "sanket";
		a= "Bhau";
		// garbage collector scp main work nhi krta 
		// scp ki purani waise hi store rehti hain..
		System.out.println(a);
		
		
	}
	
}
