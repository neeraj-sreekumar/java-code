class Myclass{
			int id=100;
			static String message="welcome";
			String message2="hi";
			public static void main(String[] args)
				{
					int age=12;
					
					Myclass obj=new Myclass();
					Myclass obj2=new Myclass();
					obj2.id=200;
					//obj2.id=3;
					System.out.println("message is"+message);
					System.out.println("first id is" +obj.id);
					System.out.println("age"+age);
					System.out.println("message2"+obj.message2);
					System.out.println("second id is "+obj2.id);
				}
			}