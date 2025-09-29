package pojo;

public class Product {
	private String title;
	private double price;
	private String description;
	private String image;
	private String category;
	
	//constructor
	
	public Product(String title, double price, String description, String image, String category)
	{
		this.title = title;
		this.price = price;
		this.description = description;
		this.image = image;
		this.category = category;
	}
	
	public String getTitle()
	{
		return title;
	}
	
	public void setTitle(String title)
	{
		this.title = title;
	}
	
	public double getPrice()
	{
		return price;
	}
	
	public void setPrice(double price)
	{
		this.price = price;
	}
	
	public String getdescription()
	{
		return description;
	}
	
	public void setdescription(String description)
	{
		this.description = description;
	}
	
	public String getimage()
	{
		return image;
	}
	
	public void setimage(String image)
	{
		this.image = image;
	}
	
	public String getcategory()
	{
		return category;
	}
	
	public void setcategory(String category)
	{
		this.category = category;
	}
}


