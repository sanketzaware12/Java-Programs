package Array;

import java.util.Scanner;

import AccessModifier.access2;

public class Array extends access2 {
	public static void main(String[] args) {
		
/*
		int[] arr= {2,5,7,11,22,8,13,17,19,23};
		for (int i = 0; i < arr.length; i++) {
			int count=1;
		for (int j = 2; j < arr.length/2; j++) {
				if (arr[i]%j==0) {
					count++;
					
				}
		
			}
			if (count<=2) {
				System.out.println(arr[i]);
			}
		}
		
	*/	
//===============================================================================		
		
		/*	   
		 Array equal checks method..
		 
		 
					int a[]= {1,2,3,4,5};
					int b[]= {1,2,3,4,5};
					
						System.out.println(Arrays.equals(a, b)); 
						
						// methods hmesha boolean  main output deti hain...
						// array ke elements same hain ya nhi ye check krne ki method...
			
		*/

			//============================================================================================
			
		/*	
							          	// array ki length check krne ki  method...
					
						int a[]= {10,20,67,28,92};
						int b[]= {37,29,29,29,29};
					
							if(a.length == b.length) {
						
									System.out.println( " Arrays length are equal..");
							}else {
							
									System.out.println("Arrays length are different..");
							}
			
		*/
			
		//===============================================================================================	

		/*
		 
			                                 //without loop print array... 
			
			int a[]= {10,20,67,28,92};
			
			                                       //array print without any loop...
			
			System.out.println("without loop print array: "+ Arrays.toString(a));
			
			
			String b=Arrays.stream(a).mapToObj(String::valueOf).collect(Collectors.joining(" "));
			
			
			System.out.println("Remove brackets: " +b);
			
		*/
			
		//===================================================================================================
			
		/*
			String[] a={"abc","csv","jdj"};
			
			                                               // String join 
			
			System.out.println(String.join(",",a ));
			
		*/
			
		//===============================================================================================
			
		/*	

			int arr[]= {1,2,3,4,5};
			
			for (int i = 0; i < arr.length; i++) {
				                                // array chya pratek value cha square.
				int temp = arr[i]*arr[i];
				
				System.out.println(temp);
				
			}
			
		*/
		//===============================================================================================
		/*	
			
			int arr[]= {19,45,85,90,200};
			
			int max=arr[0];
			
			for (int i = 0; i < arr.length; i++) {
				                                      // max number of array...
				if(arr[i]>max) {
					max=arr[i];
				}
				
			}
			
			System.out.println(max);
			
		*/	
			
		//===============================================================================================	
				
		/*
		 
		int arr[]= {19,45,85,400,90,500,200};
			
			int min=arr[0];
			
			for (int i = 0; i < arr.length; i++) {
				                                // min number of array...
				if(arr[i]<min) {
					min=arr[i];
				}
				
			}
			
			System.out.println(min);
			
		
			
		//==================================================================================================
		
			
		int arr [] = { 23,52,48,2,91,98,4,8,};

		System.out.println("even : ");
		for (int i : arr) {
			if(i%2==0) {
				System.out.println( i);
			}
		}



		System.out.println("odd : ");
		for (int j : arr) {
			if(j%2 != 0) {
				System.out.println(j);
			}
		}
			
		*/	
		//==================================================================================================
/*		
			
		int arr[]= {10,20,20,20,20,20,50,60,70,80,80,70,60,30};
		
		for (int i = 0; i < arr.length; i++) {
			boolean flag=false;
			for (int j = i+1; j < arr.length; j++) {
				
				                       // duplicates value print array.
				if(arr[i]==arr[j]) {
					flag=true;
					break;
				}
				
			}
			if(flag) {
				continue;
			}
			int count=0;
			for (int k = 0; k < arr.length; k++) {
				if(arr[i]==arr[k]) {
					count++;
				}
			}
			if(count>1) {
			System.out.println(arr[i]+" "+count);
			
			}
		}
		

		//==================================================================================================

		
			Scanner sc = new Scanner(System.in);
			System.out.println("enter number");
			int n = sc .nextInt();
			int a [] = new int[n];
			
			a[0] = 0;  // fibonacci series
		    a[1] = 1;
			
			 
			for (int i = 2; i <n; i++) {
				 a[i] = a[i - 1] + a[i - 2]; // index ke character ke addition krta hai ye 
				 
				 System.out.print(a[i]+" ");
		    }
				System.out.println();
				
				for (int x : a) {
					System.out.print(x+" ");
					// pure a ko print kiya hain..
					
				}
		
			*/
		//========================================================================================	
		/*	
			 // Duplicates remove in array
			int arr[]= {2,3,4,5,4,3,1};
			
			for(int i=0;i<arr.length;i++) {
				
				int count=0;//unique
				
				for(int j = 0;j<i;j++) {
					if(arr[i]==arr[j]) {
						count = 1;//duplicate
						break;
					}
				}
				if(count == 0) {//unique
					System.out.print(arr[i]+" ");
						
					}
				}
/*
//====================================================================
			
		
		
		
		int arr1[]= {1,2,3};
		int arr2[]= {1,2,3};
		if(arr1.equals(arr2)) { // false because its check address  isko arry ne override nhi kiya
			//== ye bhi address check krta hain or 
			System.out.println("Same");
		}else {
			System.out.println("not same"); 
		}
		
		*/
		
//==============================================================================================
	/*	
		int arr[]= {2,3,2,4 ,4};
		
		for(int i=0;i<=arr.length;i++) {
			for(int j =i+1;j<=arr.length-1;j++) {
				if(arr[i]+arr[j]==4) {
					int sum=arr[i]+arr[j];
					System.out.println(arr[i]+" + "+arr[j]+" = "+sum);
				}
			}
		}
		*/
		
//========================================================================================
	/*	
		int arr [] = {0,0,0,1,2,3,4};
		
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = i+1; j < arr.length; j++) {
				if (arr[i]<arr[j]) {
					int temp =arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]);
		}
	*/
		
//==========================================================================
		
		int arr [] = {1,2,3};
		
		int lindex = arr.length-1;
		
	 arr[lindex]= arr[lindex]+1;
	 
	 for (int i : arr) {
		System.out.print(i);
	}
		
		
	}
}
		
	
		
		
		
			
	


















