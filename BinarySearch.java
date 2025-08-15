package com.practise.objects;

public class BinarySearch {
	 public static void main(String[] args) 
	    {
		 int[] arr= {1,2,3,5,8,10};
		 int n=10;
		 System.out.println(binarSearchWithRecursion(arr,n,0,arr.length-1));
		 System.out.println(binarySearch(arr,n));
	    }
	 
	 //Approach 1
	 static int binarySearch(int[] arr,int target) {
		 int left=0;
		 int right=arr.length-1;
		 while(left<=right) {
			 int mid=left+(right-left)/2;
			 if(target == arr[mid]) {
				 return mid;
			 }
			 else if(target<arr[mid]) {
				 right = mid-1;
			 }
			 else {
				 left=mid+1;
			 } 
		 }
		
		return -1;
		 
	 }
	 
	 //using recursion
	 static int binarSearchWithRecursion(int[] arr,int target,int l,int r) {
			 if(l>r) return -1; 
		 int mid = l+(r-l)/2;
		 if(target == arr[mid]) return mid;
		 if(target<arr[mid]) return binarSearchWithRecursion(arr,target,l,mid-1);
		 return binarSearchWithRecursion(arr,target,mid+1,r); 
	 }

}
