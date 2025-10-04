package com.bhavesh16281.basics.part_1;

import java.util.Scanner;

public class ArithmeticOperations2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		
		System.out.println("Addition: "+(a+b));
		System.out.println("Substraction: "+(a-b));
		System.out.println("Multiplication: "+(a*b));
		if(a!=0 && b!=0) {
			System.out.println("Division: "+(a/b));
			System.out.println("Modulo: "+(a%b));
		}
		
	}

}
