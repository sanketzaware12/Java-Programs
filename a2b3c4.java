package String;

public class a2b3c4 {
	public static void main(String[] args) {
	String s = "2a3b4c5d";
	int dig=0;
	for(int i =0;i<=s.length()-1;i++) {
		
		char ch=s.charAt(i);
		if(Character.isDigit(ch)){
			dig=(ch-'0');
	  }	else {
		  for (int j = 0; j < dig; j++) {
			System.out.print(ch);
		}
		  System.out.print(ch);
	  }
	}
  }
}
