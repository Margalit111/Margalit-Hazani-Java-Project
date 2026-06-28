package show_in_school;

//enum Period { WINTER, SPRING, SUMMER, AUTUMN,FULLYEAR }

public abstract class Social_activity {

	public String activity_name;
	public Monthes period;
	public double cost;
	public abstract void play();
	
	public String getActivity_name() {
		return activity_name;
	}
	public void setActivity_name(String activity_name) {
		this.activity_name = activity_name;
	}
	public Monthes getPeriod() {
		return period;
	}
	public void setPeriod(Monthes period) {
		this.period = period;
	}
	public double getCost() {
		return cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	}
	public Social_activity(String activity_name, Monthes period, double cost) {
		this.activity_name = activity_name;
		this.period = period;
		this.cost = cost;
	}
	public Social_activity() {
	}
	@Override
	public String toString() {
		return "Social_activity [activity_name=" + activity_name + ", period=" + period + ", cost=" + cost + "]";
	}
	
}

