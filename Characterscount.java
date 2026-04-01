package String;

public class Characterscount {
	public static void main(String[] args) {

		String s = "sanket";

		int count = 0; // words count in string....

		for (int i = 1; i <= s.length() ; i++) {
			System.out.println(i);
			count++;
		}

		System.out.println(count + "  " + "words in string");
	}

}
