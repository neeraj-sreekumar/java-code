import java.util.Scanner;
class Multipilcationtable{
   			public static void main(String[] args){
			 	Scanner obj=new Scanner(System.in);
			     	System.out.println("enter a number");
			 	int n=obj.nextInt();
				System.out.println("multiplication table of "+n);
				System.out.println("_______________________________");
				for(int i=1;i<=10;i++){
					int y=i*n;
					System.out.println(n+ " x " +i +"=" +y);
				}
			}
		}
			