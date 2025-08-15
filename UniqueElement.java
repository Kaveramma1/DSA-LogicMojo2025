package com.practise.objects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UniqueElement {
	
		public static void main(String[] args) {
			int arr[] = {1,2,3,4,3,2,1};
			//System.out.println(findUnique(10,15));
			//System.out.println(theGreatXor(10));
			final int[] elements1 = {203, 204, 205, 206, 207, 208, 203, 204, 205, 206};
			final List<Integer> a = new ArrayList<>();
			for (int i = 0; i < elements1.length - 1; i++) {
				a.add(elements1[i]);
			}
	 
			final int[] elements2 = {203, 204, 204, 205, 206, 207, 205, 208, 203, 206, 205, 206, 204};
			final List<Integer> b = new ArrayList<>();
			for (int i = 0; i < elements2.length - 1; i++) {
				b.add(elements2[i]);
			}
	 
			System.out.println(missingNumbers(a,b));
			
		}
		
		static int findUnique(int l,int r) {
			int xora=0;
			List<Integer> values = new ArrayList<>();
			for(int i=l;i<=r;i++) {
				for(int j=i;j<=r;j++) {
					xora = i^j;
					values.add(xora);
				}
				
			}
			Collections.sort(values);
			int num = values.get(values.size()-1);
			return num;
		}
		
		/*
		 * static void binarydecimal(int num) { String binaryString =
		 * Integer.toBinaryString(num); binaryString;
		 * 
		 * }
		 */
		
		public static long theGreatXor(long x) {
			long count = 0;
			long bit = 1;
			while (bit <= x) {
				if ((x & bit) == 0) {
					count += bit;
				}
				bit <<= 1;
			}

			return count;

		}
		
		public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr) {

			for (int i = 0; i < arr.size(); i++) {
				brr.remove(arr.get(i));
			}
			final Set<Integer> set = new HashSet<>(brr);
			final List<Integer> crr = new ArrayList<>(set);
			Collections.sort(crr);
			return crr;

		}
		
		 public static long flippingBits(long n) {
			    // Write your code here
			        return Integer.toUnsignedLong((int)~n);

			    }

}
