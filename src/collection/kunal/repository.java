package collection.kunal;
import java.util.*;

interface BookRepository{
	boolean isAddBook(Books book);
	ArrayList printBooks();
}

interface UserRepository{
	Boolean isAddUser(User user);
	ArrayList printUsers();
}

interface TeacherRepository{
	boolean isAddTeacher(Teachers teacher);
	boolean isValidTeacher(int id);
	ArrayList PrintTeachers();
}


class BookRepositoryImpl implements BookRepository {
	
	ArrayList books = new ArrayList(); // array list to store data of books	
	
	public boolean isAddBook(Books book){
		Object bs = this.getbookById(book.getId());
		return bs == null ? books.add(book): false;
	}
	
	public ArrayList printBooks() {
		return books;
	}
	private Books getbookById(int bookId) {
		boolean flag = false;
		Books b = null;
		for(Object o : books) {
			b = (Books) o; 
			if(b.getId() == bookId) {
				flag = true;
				break;
			}
		}
		return flag ? b : null;
		
	}
	
}

class TeacherImpl implements TeacherRepository{
	
	ArrayList teachers = new ArrayList(); // array list to store data of teachers.
	
	public boolean isAddTeacher(Teachers teacher) {
		Object ts = this.getTeacherById(teacher.getId());
		return ts == null ? teachers.add(teacher) : false;
	}
	
	//returns arrayList
	public ArrayList PrintTeachers() {
		return teachers;
	}
	
	//get teacher by id (return the object if found)
	private Teachers getTeacherById(int id){
		boolean flag = false;
		Teachers ts = null;
		for(Object t : teachers) {
			ts = (Teachers)t;
			if(ts.getId() == id) {
				flag =  true;
				break;
			}
		}
		return flag ? ts : null;
	}
	// helper function to check if teacher is present in array list (for Boolean results)
	public boolean isValidTeacher(int id) {
		Object validT = getTeacherById(id);
		return validT == null? false : true;
	}
} 

class UserImpl implements UserRepository{
	ArrayList users = new ArrayList(); // array list to store data of users / students

	// to check if user added successfully i.e student
	public Boolean isAddUser(User user) {
		Object us = this.getUserById(user.getId());
		
		return us == null ? users.add(user) : false;
	}
	
	// to find the student by id. if present return the user object
	private User getUserById(int id) {
		boolean flag = false;
		User u = null;
		for(Object us : users) {
			u = (User)us;
			if(u.getId() == id) {
				flag = true;
				break;
			}
		}
		return flag ? u : null; 
	}
	//function to print all students i.e users
	public ArrayList printUsers() {
		return users;
	}
	
	
}

