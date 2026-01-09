package collection.kunal;
import java.util.*;

/*ClientApp: ClientApplication means a class which contain main method and from developer can pass input and get results and client application create object of model class and store data in it and pass to service layer 
*/
public class ManageLibrary {
	static ServicesProvideBook bookServices = new BookServices();
	static ServicesProvideTeacher teacherServices = new TeacherServices();
	static ServicesProvideUser userServices = new UserServices();
	
	public static void main(String ...x) {
		Scanner sc = new Scanner(System.in);
		/*
		 * System.out.println("Enter the book name, author name, price of book"); String
		 * name = sc.next(); String author = sc.next(); double price = sc.nextDouble();
		 * Books b = new Books(name, author, price); boolean flag =
		 * BookServices.addBook(b); if(flag) { System.out.print(flag); } else {
		 * System.out.println(flag); }
		 */
		do {
			System.out.println("\n1. add book \n2. add Teacher \n3. add Student\n4. show Student\n5. show teachers\n6. show books\n7. Exit");
			int ch = sc.nextInt();
			if(ch == 7) {
				System.out.print("You chhose to Exit, See you again");
				break;
			}
			switch(ch) {
			case 1:
				System.out.println("Enter your teacher ID");
				int tid = sc.nextInt();
				if(teacherServices.isValidTeacher(tid)) {
					System.out.println("Enter the id of book, name of book, name of Author, price of Book");
					int bid = sc.nextInt();
					String name = sc.next();
					String author = sc.next();
					double price = sc.nextDouble();
					Books book = new Books(bid, name, author, price);
					boolean flag = bookServices.addBook(book);
					String str = flag ? "Book Added" : "Book not added";
					System.out.println(str);
				}
				else {
					System.out.print("your Teacher ID not Found \nplease register your ID to add book");
				}
				break;
				
			case 2:
				System.out.println("Enter teacher ID and name");
				tid = sc.nextInt();
				String tname = sc.next();
				Teachers teacher = new Teachers(tid, tname);
				boolean flag = teacherServices.addTeacher(teacher);
				String msg = flag ? "Teacher added successsfully" : "teacher not added";
				System.out.println(msg);
				break;
				
			case 3:
				System.out.println("Enter your teacher ID");
				tid = sc.nextInt();
				if(teacherServices.isValidTeacher(tid)) {
					System.out.println("Enter the name of Student, Roll no of student, id of student");
					String name= sc.next();
					int roll = sc.nextInt();
					int id = sc.nextInt();
					User Student = new User(id, roll, name);
					flag =userServices.addUser(Student);
					msg = flag ? "Student Added successfully" : "Student Not Added";
					System.out.println(msg);
				}
				else {
					System.out.print("your Teacher ID not Found \nplease register your ID to add book");
				}
				break;
				
			case 4:
				ArrayList alstud = userServices.printUser();
				System.out.println("Roll No \t ID \t Name");
				for(Object o : alstud) {
					User user= (User)(o);
					System.out.println(user.getRollNo()+"\t"+user.getId()+"\t"+user.getName());
				}
				break;
				
			case 5:
				ArrayList altea = teacherServices.printTeacher();
				System.out.println("ID \t Name");
				for(Object o : altea) {
					Teachers tea= (Teachers)(o);
					System.out.println(tea.getId()+"\t"+ tea.getName());
				}
				break;
				
			case 6:
				ArrayList alBook  = bookServices.printBook();
				System.out.println("ID \t Name \t author \t price");
				for(Object o : alBook) {
					Books books= (Books)(o);
					System.out.println(books.getId()+"\t"+books.getName()+"\t"+books.getAuthor()+"\t"+books.getPrice());
				}
			default:
				System.out.println("You Chosen Wrong Option Please Try Again");
				
			}
		 }
		 while(true);
		
	}
}
