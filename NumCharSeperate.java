package String;

public class NumCharSeperate {

	public static void main(String[] args) {
		String s = "s278912an@#%HVAdedi224zzeDWSDW";

		String letters = "";
		String digits = "";
		String special = "";

		for (int i = 0; i < s.length(); i++) {

			char ch = s.charAt(i);

			if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'z') {

				letters = letters+ ch + " "; 

			} else if (ch >= '0' && ch <= '9') {

				digits = digits +ch+" ";

			} else {
				special = special + ch+" ";

			}

		}
			
		System.out.println(letters);
		System.out.println(digits);
		System.out.println(special);
	}

}