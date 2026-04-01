package Array;

import java.util.Arrays;

public class Kth_Elementfind {

	public static int largestElement(int arr[], int k) {
		Arrays.sort(arr);

		return arr[arr.length - k];// array main se hume second largest number chahiye ya fir hum k ko jo value denge us number ka 
		// largest number return krega
	}

	public static int smallestElement(int arr[], int k) {
		Arrays.sort(arr);

		return arr[k - 1]; // array main se hume second smallest number chahiye ya fir hum k ko jo value denge us number ka 
		// smallest number return krega.
	}

	public static void main(String[] args) {

		int arr[] = { 23, 43, 4, 5, 3, 1 };
			
		//kth largest  number of array... 
		System.out.println("Largestest Element of array :-  " + largestElement(arr, 1));

		
		//kth largest  number of array...
		System.out.println("Smallest Element of array :-  " + smallestElement(arr, 2));

	}

}
