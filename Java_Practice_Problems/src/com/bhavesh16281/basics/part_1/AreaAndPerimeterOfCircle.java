package com.bhavesh16281.basics.part_1;

import java.util.Scanner;

public class AreaAndPerimeterOfCircle {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double pi = Math.PI;
		double a = sc.nextDouble();
		System.out.println("Area of Circle: "+(pi*a*a));
		System.err.println("Perimeter of Circle: "+(2*pi*a));
		
	}

}
