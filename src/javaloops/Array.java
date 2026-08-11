package javaloops;

public class Array {
	public static void main(String[] args) {
		int [] a = {33342,2123,42,711,1221,505,77};
		for(int i =0; i<a.length;i++) {
			int count=0;
			int n=a[i];
			while(n!=0) {
				int remainder = n%10;
				count++;
				n=n/10;
			}
			System.out.println(a[i]+ "--- " +count);
		}
	}

}
