package Singleton;

 class Singleton2 {
 
	private static Singleton2 obj;        
	
	private Singleton2()
	{
		System.out.println("Instance Created");
	}
	
	public static Singleton2 getInstance()
	{
		if (obj == null) {
			obj = new Singleton2();
		}
		return obj;
	}
	
	public void test1()
	{
		System.out.println("First Method");
	}
	
	public void test2()
	{
		System.out.println("Second Method");
	}
	
	public void test3()
	{
		System.out.println("Third Method");
	}
}

public class SingletonClass {

	public static void main(String[] args) {
		
		Singleton2.getInstance().test1();
		Singleton2.getInstance().test2();
		Singleton2.getInstance().test3();
  
	}

}
