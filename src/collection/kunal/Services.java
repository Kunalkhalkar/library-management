package collection.kunal;
import java.util.*;
interface ServicesProvideBook{
	boolean addBook(Books book);
	ArrayList printBook();
	
}

interface ServicesProvideTeacher {
	boolean addTeacher(Teachers teacher);
	boolean isValidTeacher(int id);
	ArrayList printTeacher();
}

interface ServicesProvideUser{
	boolean addUser(User user);
	ArrayList printUser();
}

class BookServices implements ServicesProvideBook{
	BookRepository bookRepo = new BookRepositoryImpl();
	public boolean addBook(Books book){
		return bookRepo.isAddBook(book);
	}
	//returns the books
	public ArrayList printBook() {
		return bookRepo.printBooks();
	}
}

// teacher service class
class TeacherServices implements ServicesProvideTeacher{
	TeacherRepository teacherImpl = new TeacherImpl(); //(reference of interface) create the object of teacher repository layer
	public boolean addTeacher(Teachers teacher) {
		return teacherImpl.isAddTeacher(teacher);
	}
	
	public boolean isValidTeacher(int id) {
		return teacherImpl.isValidTeacher(id);
	}
	
	public ArrayList printTeacher() {
		return teacherImpl.PrintTeachers();
	}
}

// User service class
class UserServices implements ServicesProvideUser{
	UserRepository userRepository = new UserImpl();
	public boolean addUser(User user) {
		return userRepository.isAddUser(user);
	}
	
	public ArrayList printUser() {
		return userRepository.printUsers();
	}
}
