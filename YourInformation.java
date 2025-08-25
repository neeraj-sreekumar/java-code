import java.util.Scanner;
class YourInformation{
			public static void main(String[] args)
				{
					Scanner obj=new Scanner(System.in);
					System.out.println("enter name : ");
					String name=obj.nextLine();
					
					System.out.println("enter emailadress : ");
					String email=obj.next();
					
					System.out.println("enter phone number : ");
					String phone=obj.next();
	
					System.out.println("enter course : ");
					String course=obj.next();
					
					System.out.println("name : "+name);
					System.out.println("email : "+email);
					System.out.println("phone number : "+phone);
					System.out.println("course : "+course);
				}
			}

					