class Add
{
	Add(int a,int b)
	{
		int c=a+b;
		System.out.println("Addition ::"+c);
	}
	Add(int a,int b,int c)
	{
		int n=a+b+c;
		System.out.println("Addition ::"+n);
	}
	Add(int a,int b,int c,int d)
	{
		int n=a+b+c+d;
		System.out.println("Addition ::"+n);
	}
	Add(float a,float b)
	{
		float c=a+b;
		System.out.println("Addition ::"+c);
	}
}
class main2
{
	public static void main(String args[])
	{
		Add a=new Add(100,200);
		Add b=new Add(100,200,300);
		Add c=new Add(100,200,300,400);
		Add d=new Add(100.2f,200.4f);
	}
}
		