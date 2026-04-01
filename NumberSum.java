package String;
import java.util.Iterator;

public class NumberSum {
	public static void main(String[] args) {
		String s = "a11n11ke11t";
		int sum = 0;
		int num = 0;
		
		
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);// ek ek digit ghetoy ithun
			
			if (ch >= '0' && ch <= '9') {
				num = num * 10 + (ch - '0'); // ith fkt number bnvtoy apn
			}
			
			
			else {
				sum = sum + num;//if chi condition false asel tva addition hoti
				num = 0; // num reset
			}
			
				
		}

		sum = sum + num; // last num addition 
		System.out.println(sum); //print sum of all numbers
	}
}
