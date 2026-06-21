/* 
The purpose of creating a singleton class is to ensure that only a single instance or a limited
number of instances of the class can be created....
if we created multiple references,all references point the same object.
*/

class A 
{
 private static A a1;
int x,y;

private A()
{}
void get(int a,int b)
{
	x=a;
	y=b;
}
void show()
{
	System. out.println("x=" + x);
	System.out.println("y=" + y);
}
public static A getObject()
{
	if(a1==null)
	{
		a1=new A();
	}
	return a1;
}
}
class Singleton
{
	public static void main(String ar[])
	{
		A a1 = A.getObject();
		A a2 =A.getObject();
		a1 .get(10,20);
		a2.show();
		a1.show();
	}
}
