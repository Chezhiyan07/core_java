package Conditionalstatement;
import java.util.*;
public class Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner s =new Scanner(System.in);
        double base_sal=50000;
        int leave,rating;
        System.out.println("enter your leave days");
        leave=s.nextInt();
        System.out.println("enter your performance rating");
        rating = s.nextInt();
        double leavededuction=0;
        if(leave>5);
        {
        	leavededuction =(leave-5)*500;        }
        double performance =0;
        if(rating>=90) {
        	performance = 0;
        }
        else if(rating>=75) {
        	performance = base_sal*(0.02);
        }
        else {
        	performance=base_sal*0.05;
        }
        double final_salary=(base_sal - leavededuction - performance);
        System.out.println("final salary is :"+final_salary);	
	}

}
