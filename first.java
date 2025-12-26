 class Student
 {
	int rollno;
	String name;

	void display()
	{
		System.out.println(rollno + "" + name);
		final int a = 300;
		System.out.println(a);
	}
	public static void main(String[] args)
	{
		Student s1 = new Student();
		s1.rollno = 100;
		s1.name = "Amit" ;
		s1.display();
		 
		
	}
 }