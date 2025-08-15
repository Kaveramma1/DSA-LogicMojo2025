package com.practise.objects;

public class Bits {
	
	public static void main(String[] args) {
		System.out.println(getBit(10,2));
		System.out.println(setBit(10,2));
		System.out.println(clearBit(10,2));
	}
	
	static boolean getBit(int n, int i) {
		if((n & (1<<i)) !=0 ) {
			System.out.println("bit is set");
		}else {
			return false;
		}
		return false;
	}
	
	static int setBit(int n,int i) {
		return (n | (1<<i));
	}
	
	static int clearBit(int n, int i) {
		return (n & (~(1<<i)));
	}

}
