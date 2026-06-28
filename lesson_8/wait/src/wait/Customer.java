package wait;

public class Customer implements Runnable {
	private String name;
	private Stand s;
	private double totalExpenses;
	public Customer(String name) {
		super();
		this.name = name;
	}
	public Customer(Stand s, double totalExpenses) {
		super();
		this.s = s;
		this.totalExpenses = totalExpenses;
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
	@Override
	public String toString() {
		return "Customer [name=" + name + ", s=" + s + ", totalExpenses=" + totalExpenses + "]";
	}
	public double getTotalExpenses() {
		return totalExpenses;
	}
	public void setTotalExpenses(double totalExpenses) {
		this.totalExpenses = totalExpenses;
	}
	@Override
	public void run() {
		this.totalExpenses+=s.buy();	}
}
