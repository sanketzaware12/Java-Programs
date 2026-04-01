package String;

public class StringNumSum {

	public static void main(String[] args) {

	/*	
		
		
		String s = "test789"; // String ghetli tyat num ahe..

		int sum = 0; // Temp var..

		for (int i = 0; i < s.length(); i++) {

			char ch = s.charAt(i); // string chya index mdhla char ghet

			if (ch >= '1' && ch <= '9') { // 1 te 9 mdhl char as tr if block execute hot

				sum = sum + (ch - 48); // seperate
			}

		}
		System.out.println(sum);

		
		*/
		
//==================================================================		

		
		        String s = "java5is3easy2";
		        int sum = 0;

		        for (char ch : s.toCharArray()) {
		            if (Character.isDigit(ch)) {
		                sum += Character.getNumericValue(ch);
		            }
		        }
		        System.out.println("Sum = " + sum);
	}
		
	}


