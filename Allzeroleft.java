package String;

public class Allzeroleft {

	
	public static void main(String[] args) {
		String s = "02030500630";
		String r = "";
		String all="";
		for (int i = 0; i < s.length(); i++) {
			
				if('0'==s.charAt(i)) {
					
					r=r+s.charAt(i);
					
				}else {
					
					all=all+s.charAt(i);
					
				}	
			}	
		r=r+all;
		System.out.println(r);	
	}
}
	
	
	//========================================================7u
	/*
	
	public static void main(String[] args) {
		
		String  s= "345002304056";
		String empty ="";
		int count = 0;
		
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			if(ch=='0') {
				count++;
			}else {
				empty=empty+ch;
			}
		}
		for (int j = 0; j < count; j++) {
			empty=empty+'0';
		}
		System.out.println(empty);
		
			*/
	









