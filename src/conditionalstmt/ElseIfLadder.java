package conditionalstmt;

import java.util.Scanner;

public class ElseIfLadder {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter marks");
		double marks = sc.nextDouble();
		double totalmarks = 600;
		double percentage =marks/totalmarks*100;
		System.out.println("Percentage is="+percentage);
		if(percentage >=90 && percentage<=100) {
			System.out.println("O grade");
		}
		else if(percentage>=80 && percentage<90) {
			System.out.println("A grade");
		}
		else if(percentage>=70 && percentage<80) {
			System.out.println("B grade");
		}
		else if(percentage>=60 && percentage<70) {
			System.out.println("C grade");
		}
		else if(percentage>=50 && percentage<60) {
			System.out.println("D grade");
		}
		else {
			System.out.println("Backlog is there");
		}
		
	}
}
