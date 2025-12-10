package Conditionalstatement;
import java.util.*;
public class Neastedif {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner s=new Scanner(System.in);
       System.out.println("Enter the rating");
       int num =s.nextInt();
       if(num>=1) 
    	 if(num>=10 && num<20) {
    		 System.out.println("Average");
    	 }
    	 else if(num>=20 && num<50) {
    		 System.out.println("good");
    	 }
    	 else if(num>=50 && num<=100) {
    		 System.out.println("super");
    	 }
    	 else {
    		 System.out.println("bad");
    	 }
       else {
		System.out.println("invalid number zero");
	}
}
}