package String;

public class OccurenceofString {
	public static void main(String[] args) {
		String s = "success";
	
		for(int i = 0 ; i<s.length();i++) {
			char ch = s.charAt(i);
			boolean flag = false;
			
		
			
			for(int j = 0; j<i; j++) {
				if(s.charAt(j)==ch) {
					flag=true;
					break;
				}
				}
			 if (flag) {
				 continue;
			 }
			 
			int count = 0;
			for(int k = 0; k < s.length();k++) {
				if(ch==s.charAt(k)){
				count++;
			}
			}
			
			System.out.println(ch+"  "+count);
			}
		}
	}


