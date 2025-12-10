package Operater;
import java.util.*;

public class Arithmetic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s=new Scanner(System.in);
		int a,b;
		System.out.println("enter the numbers");
        a=s.nextInt();
        b=s.nextInt();
        System.out.println("sum a and b: " + (a+b));
        System.out.println("difference a and b: "+(a-b));
        System.out.println("product a and b: "+(a*b));
        System.out.println("division a and b: "+(a/b));
	}

}
