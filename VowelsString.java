
package String;

public class VowelsString {

	public void vowels() {
		String str = "i am a best student.";
		String Vowels = "aeiouAEIOU";

		for (int i = 0; i < str.length(); i++) {
			for (int j = 0; j < Vowels.length(); j++) {
				if (str.charAt(i) == Vowels.charAt(j)) {

					System.out.print(str.charAt(i));

				}

			}
		}

	}

	
	
	public static void main(String[] args) {

		String s = "Sanket Zaware";

		int count = 0;

		for (int i = 1; i <= s.length() - 1; i++) {

			char ch = s.charAt(i);// charAt(i) method hi tya index ch char ghete an ch varaible mdhe store krte

			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				System.out.println(ch);// print vowels.
				count++;
			}

		}

		System.out.println("vowels : " + count);// count vowels..

		VowelsString v = new VowelsString();
		v.vowels();
	}
}
