package com.bhavesh16281.basics.part_1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class SumOfBinary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		ArrayList<Integer> binOfa = decimalToBinary(a);
		ArrayList<Integer> binOfb = decimalToBinary(b);
		System.out.println(binOfa.reversed());
		
		System.out.println(binOfb.reversed());
		
		String sumOfbin = findSum(binOfa, binOfb);
		System.out.println(sumOfbin);

	}

	private static String findSum(ArrayList<Integer> binOfa, ArrayList<Integer> binOfb) {
		
		String sum = null;
		return sum;
	}

	private static ArrayList<Integer> decimalToBinary(int a) {
		// TODO Auto-generated method stub
		ArrayList<Integer> result = new ArrayList<Integer>();
		int i = 0;
		while(a>0) {
			int j = a%2;
			
			result.add(j);
			a = a/2;
			i++;
		}
		return result;
	}

}
