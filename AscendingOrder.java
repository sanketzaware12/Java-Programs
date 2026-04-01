package Array;

import java.util.Iterator;

public class AscendingOrder {
	public static void main(String[] args) {
		
		
//Ascending order....		
		
		int arr[]= {12,30,40,5,2};
		for (int i = 0; i < arr.length; i++) {
			for (int j = i+1; j < arr.length; j++) {
				
				if(arr[i]>arr[j]) {
					int temp = arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
				
			}
			
		}
		System.out.print("Ascending order Array : ");
		for(int i=0;i<=arr.length-1;i++) {
			System.out.print(arr[i]+" ");
		}
		
		
		
		
//========================================================================================================
		
		System.out.println();
		
		
		
		
	//Descending order...
		
		
		int arr1[]= {12,30,40,5,2};
		for (int i = 0; i < arr1.length; i++) {
			for (int j = i+1; j < arr1.length; j++) {
				
				if(arr1[i]<arr1[j]) {
					int temp = arr1[i];
					arr1[i]=arr1[j];
					arr1[j]=temp;
				}
				
			}
			
		}
		System.out.print("Descending order Array: ");
		for(int i=0;i<=arr1.length-1;i++) {
			System.out.print(arr1[i]+" ");
		}
		
		
		
	}

}
