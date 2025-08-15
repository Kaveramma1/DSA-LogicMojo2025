package com.practise.objects;

public class BitManipulation {
	
	public static void main(String[] args) {
		// System.out.println(checkIthBit(10,1));
		System.out.println(checkIthBit(15, 1));
		System.out.println(isOdd(-4));
	}

	public static boolean checkIthBit(int n, int i) {
		// Your code goes here
		// String bin =Integer.toBinaryString(n);
		if ((n & (1 << i)) != 0) {
			return true;
		}

		else {
			return false;
		}

	}
	
	 public static boolean isOdd(int n) {
	        // Your code goes here
	       // int num = ~n +1;
	        if(n %2==0){
	            return true;
	        }else{
	            return false;
	        }
	    }
	 
	 

}
