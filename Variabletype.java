public class Variabletype{
			int id=100;
			static String message="welcome";
			String message2="hi";
			public static void main(String[] args)
				{
					int age=12;
					
					Variabletype obj=new Variabletype();
					obj.id=200;
					System.out.println("message is"+message);
					System.out.println("id is" +obj.id);
					System.out.println("age"+age);
					System.out.println("message2"+obj.message2);
				}
			}