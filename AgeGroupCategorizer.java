package com.codegnan.assignmentquestions;

import java.util.Scanner;

public class AgeGroupCategorizer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter age:(teenager/adult/senior)");
		int age=scanner.nextInt();
		String category=(age<=12)?"child":(age<=19)?"Teenager":(age<=64)?"adult":"senior";
		System.out.println("age:"+category);
		scanner.close();

	}

}
