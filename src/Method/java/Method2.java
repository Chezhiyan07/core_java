package Method.java;

public class Method2 {
	void meth(String fname,String lname) {
		System.out.println(fname + lname);
	}

	public static void main(String[] args) {
		Method2 obj= new Method2();
		obj.meth("mani", " bharathi");
		
		//System.out.println(meth);
		obj.meth("mani", "mekalai");
	}
}
