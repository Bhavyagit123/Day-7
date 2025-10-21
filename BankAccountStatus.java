package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class BankAccountStatus {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter account balance:");
		double balance=scanner.nextDouble();
		String status=(balance>=1000)?"Good standing":(balance>=500)?"Low balance":"Account overdrawn";
		System.out.println("Account status:"+status);
		scanner.close();

	}

}
