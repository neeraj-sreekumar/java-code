import java.util.Scanner;
class Calcu{
			int a,b;
			int sum,sub,mult,div;		

			public static void main(String[] args)
			{
			Scanner obj=new Scanner(System.in);
			Calcu x=new Calcu();
			
			System.out.println("enter 1st number");
			x.a=obj.nextInt();

			System.out.println("enter second number");
			x.b=obj.nextInt();
			
			x.sum=x.a+x.b;
			x.sub=x.a-x.b;
			x.div=x.a/x.b;
			x.mult=x.a*x.b;
			System.out.println("addition is : "+x.sum);
			System.out.println("subtraction is : "+x.sub);
			System.out.println("multiplication is : "+x.mult);
			System.out.println("division is : "+x.div);
			
			
			}
		}

			
			
			
			