package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class DiscountCalculation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter total shopping amount:");
		double totalAmount=scanner.nextDouble();
		double discount=(totalAmount>=1000)? totalAmount*0.20 :(totalAmount>=500)? totalAmount *0.10 :0;
		double finalAmount = totalAmount - discount;
		System.out.println("Total amount:"+totalAmount);
		System.out.println("Discount:"+discount); 
		System.out.println("final amount:"+finalAmount);
		scanner.close();

	}

}
