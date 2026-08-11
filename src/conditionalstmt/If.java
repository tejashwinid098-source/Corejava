package conditionalstmt;

import java.util.Scanner;

public class If {
	public static void main(String[] args) {
		
		//System.out.println("Enter Integer");
		//int x = sc.nextInt();
//		
//		System.out.println("Enter String");
//		String name = sc.next();
//		
//		System.out.println("Enter Boolean");
//		boolean b = sc.nextBoolean();
//		
//		System.out.println(x);
//		System.out.println(name);
//		System.out.println(b);
	//if we enter wrong data type{specified int entered boolean) we will get InputMismatchException
		
		//WAP if a person got more than 75% he should give party
		Scanner sc = new Scanner(System.in);
		int totalmarks= 50;
		System.out.println("Enter Your marks");
		int marks = sc.nextInt();
		double percentage = (marks*100)/totalmarks;
		System.out.println("Percentage="+percentage);
				
				if(percentage>75) {
					System.out.println("Give us Party");
				}else {
					System.out.println("Try hard next time");
				}
				
	}
}
		


