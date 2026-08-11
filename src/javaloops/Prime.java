package javaloops;

import java.util.Scanner;

public class Prime {
	public static boolean prime() {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the number:");
		int n=sc.nextInt();
		
		int count =0;
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		if(count==2) {
			return true;
		}else {
			return false;
		}
	}
	public static void main(String[] args) {
		boolean p=prime();
		System.out.println(p);
		
	}
}
