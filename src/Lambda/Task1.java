package Lambda;
interface name{
	void fname();
	default void display() {
		System.out.println("hello mani");
	}
}
public class Task1 {
	public static void main(String[] args) {
		name n= ()->
		{
         System.out.println("hello lambda");			
		};
		n.fname();
		n.display();
	}
	

}
