package Basics;

import java.util.*;

public class First{
	
	int v=30; //public variable
	
	static int c=20; //static variable 

public static void main(String[] args) {
	
	int a=10; //local variable
	
	System.out.println("Hello World"); //Print Hello World
	
	System.out.println("Local: "+a); 
	
	First obj=new First();
	System.out.println("Instance: "+obj.v);
	
	System.out.println("Static: "+c);
	
	
	
}


}