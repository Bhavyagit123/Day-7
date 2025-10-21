package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class TaxBracket {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter income tax:");
		double income=scanner.nextDouble();
		double tax=(income<=300000)? income*0.05:(income<=100000)? income*0.10:income*0.15;
		tax = (income > 2000000) ? tax + (tax * 0.01) : tax;
		System.out.println("Income:"+income);
		System.out.println("Tax:"+tax);
		scanner.close();

	}

}
