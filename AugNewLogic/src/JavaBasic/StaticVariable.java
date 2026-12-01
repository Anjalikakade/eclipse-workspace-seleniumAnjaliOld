package JavaBasic;

public class StaticVariable 
{
	static int  x;
	int y;
	public static void display()
	{
		//System.out.println(y); // comilation error 
		System.out.println("Static method");
	}

	public static void main(String[] args) 
	{
		StaticVariable obj = new StaticVariable();
		System.out.println(x);  // 0 zero 
		//System.out.println(y); //  error can not access non static variable in static block 
		display();
		System.out.println("instance variable value "+obj.y);
		System.out.println("Object  value "+obj); // className@12345 any value
	} 

}
