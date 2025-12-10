package Conditionalstatement;
import java.util.*;

public class Ifelselader {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner s =new Scanner(System.in);
      System.out.println("enter the mark");
     int mark = s.nextInt();
     System.out.print("your grade is : ");
      if(mark>=90 && mark<=100){
    	  System.out.println("grade A");
	}
      else if(mark>=80 && mark<90) {
    	  System.out.println("grade B");
      }
      else if(mark>=70 && mark<80) {
    	  System.out.println("grade c");
    	  
      }
      
      else 
      {
    	  System.out.println("your fail in exam");
      }
}
}