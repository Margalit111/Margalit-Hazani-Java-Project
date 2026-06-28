package h_w3;

public class Products {

	public Products(int code, String name, String depatment, double price) {
		super();
		this.code = code;
		this.name = name;
		this.depatment = depatment;
		this.price = price;
	}
	public int getCode() {
		return code;
	}
	public void setCode(int code) {
		this.code = code;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepatment() {
		return depatment;
	}
	public void setDepatment(String depatment) {
		this.depatment = depatment;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int code;
	public String name;
	public String depatment;
	public double price;
}
