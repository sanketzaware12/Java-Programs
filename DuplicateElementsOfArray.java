package Array;

public class DuplicateElementsOfArray {
	public static void main(String[] args) {
		// Duplicates remove in array
		int arr[]= {2,3,4,5,4,3,1};
		
		for(int i=0;i<arr.length;i++) {
			int count=0;//unique
			
			for(int j = 0;j<i;j++) {
				if(arr[i]==arr[j]) {
					count++;//duplicate
					break;
				}
			}
			if(count == 0) {//unique
				System.out.print(arr[i]+" ");
					
				}
			}
	}

}
