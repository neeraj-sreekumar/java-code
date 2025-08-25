package calculatorusingswitch;
import java.util.Scanner;
class Calcu{
			int a,b;
			int sum,sub,mult,div;
			String oprt;		

			public static void main(String[] args)
			{
				Scanner obj=new Scanner(System.in);
				Calcu x=new Calcu();
			
				System.out.println("enter 1st number");
				x.a=obj.nextInt();

				System.out.println("enter second number");
				x.b=obj.nextInt();
			
				System.out.println("enter the operator");
				x.oprt=obj.next();
			
				x.sum=x.a+x.b;
				x.sub=x.a-x.b;
				x.div=x.a/x.b;
				x.mult=x.a*x.b;
					switch (x.oprt){
						case "+":
						System.out.println("addition is : "+x.sum);
						break;
						case  "-":
						System.out.println("subtraction is : "+x.sub);
						break;
						case "*":
						System.out.println("multiplication is : "+x.mult);
						break;
						case "/":
						System.out.println("division is : "+x.div);
						break;
						default:
						System.out.println("wrong entry");
			
			
					}
			}
}

			
			
			
			