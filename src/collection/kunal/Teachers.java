package collection.kunal;

/*Model: Model class is basically POJO class which contain setters and getters methods and which is used for store data in object and pass to service layer and from service layer pass to repository 
*/

class Teachers {
	private int id;
	private String name;
	
	Teachers (int id, String name){
		this.id = id;
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
}
