package Encapsulation;

 class employee {
	 private String name="mani";
	 private int id=12;
	 private int salary =50000;	
	 public String getname() {
		return name;
	 }
	 public int getid() {
			return id;
		 }
	 public int getsal() {
			return salary;
		 }
	 public void setname(String N) {
		 name=N;
	 }
	 public void setid(int i) {
		 id=i;
	 }
	 public void setsal(int s) {
		 salary=s;
	 }
 }
	 public class Task2{
	 public static void main(String[] args)
	 {
	 employee e=new employee(); 
	 System.out.println(e.getname());
	 System.out.println(e.getid());
	 System.out.println(e.getsal());
	 e.setname("guna");
	 e.setid(15);
	 e.setsal(10000);
	 System.out.println(e.getname());
	 System.out.println(e.getid());
	 System.out.println(e.getsal());
	 }
	 }
	 
