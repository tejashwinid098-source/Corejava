package conditionalstmt;

import java.util.Scanner;

public class IfElse {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the number: ");
		int number =sc.nextInt();
		if(number%2!=0) {
			System.out.println(number+ " It is odd number");
		}else {
			System.out.println(number+ " It is even number");
		}
	}
}
