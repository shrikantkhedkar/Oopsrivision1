package OopsRivision.OopsRivision;

public class OopsRivision {
	int roll_no=10;
	String name="xyz";
	
	OopsRivision(){


	}
	
	public void printdata() {
		System.out.println("Roll No is :"+roll_no);
		System.out.println("Name is :"+name);
	}
	
	public static class Student {
    Student(){
    	System.out.println("Hello Constructor");
    }
	}
	public static void main(String[] args) {
		OopsRivision oops=new OopsRivision();
	//	oops.roll_no=12;
	  //  oops.name="abc";
		oops.printdata();
		
		Student s1=new Student();
	}

}
