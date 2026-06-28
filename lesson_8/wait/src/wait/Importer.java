package wait;

public class Importer implements Runnable  {
	@Override
	public String toString() {
		return "Importer [name=" + name + ", s=" + s + ", amount=" + amount + ", price=" + price + "]";
	}
	private String name;
	private Stand s;
	private int amount;
	private double price;
public Importer(String name) {
		super();
		this.name = name;
	}
public void setSaleDetails(Stand s, int amount, double price) {
    this.s = s;
    this.amount = amount;
    this.price = price;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public Stand getS() {
	return s;
}
public void setS(Stand s) {
	this.s = s;
}
public int getAmount() {
	return amount;
}
public void setAmount(int amount) {
	this.amount = amount;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
@Override
public void run() {
	s.sell(price,amount);
}
}
