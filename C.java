 


 
interface A{
	 void line1();
	 
}
interface B{
	 void line3();
	 
}
class C implements A,B{
	public void line1(){
		System.out.println("data is hidden");
	}
	public void line3(){
		System.out.println("data is not hidden hidden");
	}
	public static void main(String args[])
	{
		C obj = new C();
		obj.line1();
		obj.line3();
	}
}
