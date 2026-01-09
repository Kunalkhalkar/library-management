package collection.kunal;

/*Model: Model class is basically POJO class which contain setters and getters methods and which is used for store data in object and pass to service layer and from service layer pass to repository 
*/
class User {
	private int id;
	private int rollNo;
	private String name;
	
	User(int id, int roll, String name){
		this.id = id;
		this.name = name;
		this.rollNo = rollNo;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
}
