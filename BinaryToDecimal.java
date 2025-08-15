package com.practise.objects;

public class BinaryToDecimal {
	 public static void main(String[] args) 
	    {
		 System.out.println(binaryTodecimal("1000"));
	    }
	 
	 public static double binaryTodecimal(final String b) {
		 double decimal =0;
		 for(int i=0;i<b.length();i++) {
			 if(b.charAt(b.length()-1-i) !='0')
			 decimal  += Math.pow(2, i);
		 }
		return decimal;
		 
	 }

}
