package com.bhavesh16281.basics.part_1;

import java.util.Scanner;

public class DivOfTwo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		if(a!=0 && b!=0)
			System.out.println("Division of 2 numbers is: "+(a/b));
	}

}
