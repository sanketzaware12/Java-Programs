package Array;

public class ArrayEqualsMethod {
	public static void main(String[] args) {
		
		int arr1[]= {1,2,3};
		int arr2[]= {1,2,3};
		
		if(arr1.equals(arr2)) { // false because its check address  isko arry ne override nhi kiya
			                    //== ye bhi address check krta hain or 
			System.out.println("Same");
		}else {
			System.out.println("not same"); 
		}
		
		
		if(arr1==arr2) {//reference check krta hain..
			System.out.println("True");
		}else {
			System.out.println("False");
		}
	}

}
