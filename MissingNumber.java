package com.practise.objects;

public class MissingNumber {
	
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 6, 8, 9 };
		int n = 9;
		//System.out.println(missingNumberWithSum(arr, n));
		System.out.println(missingNumberWithNextNum(arr,n));

	}
	 
	 //Approach 3: O(n)
	 static int missingNumberWithSum(int arr[], int n) {
		int sumOfArray = 0;
		int sn=n*(n+1)/2;
		for(int num :arr) {
			sumOfArray+=num;
		}
		return sn-sumOfArray;
		 
	 }
	 
	 //TC:O(nlogn)
	 static int missingNumberWithNextNum(int arr[], int n) {
		 for(int i=0;i<n-1;i++) {
			 if(arr[i] != arr[i+1]-1) {
				 return arr[i+1]-1;
			 }
		 }
		return -1;
		 
	 }
	 
	

}
