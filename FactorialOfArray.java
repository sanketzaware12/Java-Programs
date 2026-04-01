package Array;

public class FactorialOfArray {
	public static void main(String[] args) {
	
	int arr[] = {10,20,30};

    for (int i = 0; i < arr.length; i++) {
    	
        int num = arr[i];
        
        int fact = 1;

        for (int j = 1; j <= num; j++) {
        	
            fact = fact * j;
        }

        System.out.println("Factorial of " + num + " = " + fact);
    }
}
}


