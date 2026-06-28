package wait;

public class Stand {
	private String prodactName;
	private double price;
	private boolean available;
	private int currCount;

	public Stand(String prodactName) {
		super();
		this.prodactName = prodactName;
	}

	public synchronized void sell(double p,int amount) {
		while(available) {
			try {
				
				this.wait();
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
		}
		this.price=p;
		this.currCount=amount;
		this.available=true;
		this.notifyAll();
	}
	public String getProdactName() {
		return prodactName;
	}

	@Override
	public String toString() {
		return "Stand [prodactName=" + prodactName + ", price=" + price + ", available=" + available + ", currCount="
				+ currCount + "]";
	}

	public void setProdactName(String prodactName) {
		this.prodactName = prodactName;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public int getCurrCount() {
		return currCount;
	}

	public void setCurrCount(int currCount) {
		this.currCount = currCount;
	}

	public synchronized double buy() {
		while(!available) {
			try {
				
				this.wait();
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
		}
		double totalAmount = this.currCount * this.price; 
	    
	    this.currCount = 0; 
		this.available=false;
		this.notifyAll();
		return totalAmount;
	}
	

}
