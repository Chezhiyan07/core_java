package Loop.java;
import java.util.Scanner;
public class Pattren4 {
public static void main(String[] args) {
Scanner sc=new Scanner(System.in);	
		int n=5;
		String s=sc.nextLine();
		for(int i=1;i<=n;i++) {
		for(int j=n;j>i;j--) {
			System.out.print(" ");	
		}
		for(int k=1;k<=i;k++) {
			
			
			System.out.print(s);
			
		}
	System.out.println("");
	}
		sc.close();
}
}
