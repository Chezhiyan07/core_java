package Method.java;

public class Method3 {
	public String meth(String fname,String lname) {
		return(fname + lname);
	}

	public static void main(String[] args) {
		Method3 obj=new Method3();
		String result=obj.meth("the","boys");
		System.out.println(result);
		
	}

}
