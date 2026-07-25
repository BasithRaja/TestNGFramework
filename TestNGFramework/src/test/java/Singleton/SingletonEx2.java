package Singleton;

class SingletonEX21 {
	
	private static SingletonEX21 obj;

	private SingletonEX21()
	{
		System.out.println("Instance Created");
	}
	
	public static SingletonEX21 getInstance()
	{
		if (obj == null) {
			obj = new SingletonEX21();
		}
		return obj;
	}
	
	public void test0()
	{
		System.out.println("First Method----------");
	}
	
	public void test9()
	{
		System.out.println("Second Method-----------");
	}
	
	public void test8()
	{
		System.out.println("Third Method-----------");
	}
	
}

public class SingletonEx2 {

	public static void main(String[] args) {
		
		SingletonEX21.getInstance().test0();
		SingletonEX21.getInstance().test9();
		SingletonEX21.getInstance().test8(); 
	}

}
