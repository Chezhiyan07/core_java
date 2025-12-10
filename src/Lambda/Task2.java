package Lambda;
interface num{
	void number(int a);
}


public class Task2 {
	

	public static void main(String[] args) {
	num n =(a)->
	{
		System.out.println("Square of: "+a +" is "+a*a);
		
	};
	n.number(2);
	}

}
