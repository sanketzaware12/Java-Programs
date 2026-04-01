package Array;

public class ArrayLastIndexPluse {

	public static void main(String[] args) {
		
		int [] arr = {1,2,3};
		
		int Lastindex = arr.length-1;
		
		 arr[Lastindex]= arr[Lastindex]+1;
		 
		 for (int i : arr) {
			System.out.print(i+" ");
		}

	}

}
