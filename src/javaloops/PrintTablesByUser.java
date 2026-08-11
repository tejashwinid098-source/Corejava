package javaloops;

import java.util.Scanner;

public class PrintTablesByUser {
	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the  Number of Table you want");
		int TableNumber = sc.nextInt();
		for(int i=1; i<=10;i++) {
			System.out.println(TableNumber + " * "+ i +" = "+(TableNumber*i) );
		}
	}
}
