package Method.java;

public class Method1 {
		String name() {
		String fname="mani";
		String lname="bharathi";
		return fname+lname;
	}

	public static void main(String[] args) {
		Method1 j =new Method1();
		String f=j.name();
		System.out.println("with return type no perameter");
		System.out.println(f);
		System.out.println(j.name());
				
	}

}
  