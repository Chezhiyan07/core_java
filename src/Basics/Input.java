package Basics;

import java.util.Scanner;

public class Input {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter the surname: ");
		char surname=sc.next().charAt(0);
		sc.nextLine();
		
		System.out.println("Enter your name: ");
		String name= sc.nextLine();
		System.out.println("Enter a  age: ");
		int age = Integer.parseInt(sc.nextLine());

		System.out.println("Enter a Float value: ");
		float f1 =Float.parseFloat(sc.nextLine());
		
		System.out.println("enter a double");
		double d1 = Double.parseDouble(sc.nextLine());
		System.out.println("enter the short value");
		short s1 = Short.parseShort(sc.nextLine());
		System.out.println("enter the byte value");
		byte b1 = Byte.parseByte(sc.nextLine());
		
        System.out.println("Surname: " + surname);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Float: " + f1);
        System.out.println("double: " + d1);
        System.out.println("short: " + s1);
        System.out.println("byte: " + b1);


	}

}
