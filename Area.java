import java.util.Scanner;
class Area
{ 
public static void main(String args[])
{
Scanner sc=new Scanner(System.in);
Scanner n=new Scanner(System.in);
System.out.print("Enter the Shape you want to Find Area  :");
String shape=sc.nextLine();
switch(shape)
{
	case "circle":
	{
	     float pi=3.14f;
	     System.out.print("enter the Radius :");
		 int rad=n.nextInt();
		 float carea=pi*rad*rad;
		 System.out.println("area of Circle is  :"+carea);
		 break;
	}	 
	case "rectangle":
	{
          System.out.print("enter the Length :");
		  float len=n.nextFloat();
		  System.out.print("enter the breadth :");
		  float bre=n.nextFloat();
		  float rarea=len*bre;
		 System.out.println("area of Rectangle is  :"+rarea);
		 break;
	}	 
	case "square":
	{
	     System.out.print("enter the length  :");
		 float alen=n.nextFloat();
		 float sarea=alen*alen;
		 System.out.println("Area of square is  :"+sarea);
		 break;
	}
	case "triangle":
	{
	    float v=0.5f;
	     System.out.print("enter the height  :");
         float h=n.nextFloat();
         System.out.print("enter the breadth  :");
		 float b=n.nextFloat();
		 float area=v*h*b;
		System.out.println("the area of triangleis  :"+area);
		break;
	}
	default:
	     System.out.println("circle,rectangle,square,triangle\n sryyy gaa....\nithuku mattum tha area code iruku");
		
}
}
}
	