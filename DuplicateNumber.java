package com.practise.objects;

import java.util.HashMap;
import java.util.Map;

public class DuplicateNumber {
	
	public static void main(String[] args) {
		int[] arr = {3,3,3,3,3};
		int n=4;
		//System.out.println(hashingApproach(arr));
		System.out.println(xorApproach(arr,arr.length-1));
	}
	
	static int hashingApproach(int[] arr) {
		Map<Integer, Integer> freq = new HashMap<>();
		
		for(int num: arr) {
			if(freq.containsKey(num)) {
				System.out.println("duplicate is"+num);
				return num;
			}
			freq.put(num, 1);
		}
		return -1;
	}
	
	static int xorApproach(int[] arr,int n) {
		int xora=0;
		int xorn=0;
		for(int i=1;i<=n;i++) {
			xorn^=i;
		}
		
		for(int num:arr) {
			xora^=num;
		}
		
		return xora ^ xorn;
	}

}
