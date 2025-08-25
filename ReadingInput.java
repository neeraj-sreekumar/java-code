import java.util.Scanner;
class ReadingInput{
			public static void main(String args[])
			{
				Scanner scan=new Scanner(System.in);
				System.out.println("Enter a nuber X");
				int x=scan.nextInt();
				System.out.println("X"+x);
				
				System.out.println("enter a number Y");
				int y=scan.nextInt();
				System.out.println("Y"+y);

				System.out.println("Enter your name");
				scan.nextLine();
				String name=scan.nextLine();
				System.out.println("name:"+name);
			}
		}
				
				


