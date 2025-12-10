package Encapsulation;

class student{
	private String name ="billy";
	private int age=36;
	public String getname() {
		return name;
	}
	public int getage() {
		return age;
	}
	public void setname(String Name) {
		name = Name;
}
	public void setage(int Age) {
		age = Age;
	}
}
public class Task1 {
	
	public static void main(String[] args) {
		student s=new student();
	System.out.println(s.getname());
	System.out.println(s.getage());
		 s.setage(20);
		 s.setname("mani");
		 System.out.println(s.getname());
		 System.out.println(s.getage());
		 
	}

}
