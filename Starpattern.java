import java.util.Scanner;
class Starpattern{
			public static void main(String[] args){
				Scanner obj=new Scanner(System.in);
				System.out.println("enter a number");
				int n=obj.nextInt();
				for(int i=0;i<n;i++){
					for(int j=0;j<=i;j++){
						System.out.print("x ");
					}
				System.out.println();
				}
			}
		}