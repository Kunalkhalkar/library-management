package collection.kunal;

/*Model: Model class is basically POJO class which contain setters and getters methods and which is used for store data in object and pass to service layer and from service layer pass to repository 
*/

class Books {
	private int id;
	private String name;
	private String author;
	private double price;
	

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
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	
	Books(int id, String name, String author, double price){
		this.id = id;
		this.name = name;
		this.author = author;
		this.price = price;
	}
	
}
