package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class Temperatureclassification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter the temperature :");
		double temp=scanner.nextInt();
		String result=(temp>=30)?"Hot":(temp>=15)?"Moderate":"Cold";
		System.out.println("Result:"+result);
		scanner.close();

	}

}
