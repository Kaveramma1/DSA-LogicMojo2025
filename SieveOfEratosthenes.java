package com.practise.objects;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SieveOfEratosthenes {
	public static void main(String[] args) {
		int n = 25;
		System.out.println(sieve(n));
		
	}
	
	public static List sieve(int n) {
		boolean arr[] = new boolean[n+1];
		List<Integer> values = new ArrayList<>();
		
		Arrays.fill(arr, true);
		
		for(int i=2;i<Math.sqrt(n);i++) {
			if(arr[i]) {
			for(int j=i*i;j<n;j=j+i) {
					arr[j]=false;
				}
			}
		}
		
		for(int k=2;k<n;k++) {
			if(arr[k]) {
				values.add(k);
			}
		}
		return values;
		
	}

}
