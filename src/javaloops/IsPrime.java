package javaloops;

public class IsPrime {
	public static boolean prime(int n) {
		int count=0;
		for(int i=2;i<=n/2;i++) {
			if(n%i==0)
				count++;
		}
		return count==0;
		System.out.println();
	}
	public static void main(String[] args) {
		
	}

}
