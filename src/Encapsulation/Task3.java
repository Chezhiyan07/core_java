package Encapsulation;
class bank{
	private double bal =4000;
	
	public double getbal() {
		return bal;
	}
	public void deposit(double dep) {
		bal+=dep;
	}
	public void widthraw (double wid) {
		bal-=wid;
	}
	public double balance(){
		return bal;
	}
}

public class Task3 {

	public static void main(String[] args) {
		bank b=new bank();
		System.out.println(b.balance());
		b.deposit(2000);
		System.out.println(b.balance());
		b.widthraw(3500);
		System.out.println(b.balance());
	
	}

}
