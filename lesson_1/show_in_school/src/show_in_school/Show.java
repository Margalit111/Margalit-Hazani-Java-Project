package show_in_school;

public class Show extends Social_activity{
public int num_of_actors;
public String text;

@Override
public void play() {
	System.out.println(text);
}

public int getNum_of_actors() {
	return num_of_actors;
}
public void setNum_of_actors(int num_of_actors) {
	this.num_of_actors = num_of_actors;
}
public String getText() {
	return text;
}
public void setText(String text) {
	this.text = text;
}
public Show(String activity_name, Period period, double cost, int num_of_actors, String text) {
	super(activity_name, period, cost);
	this.num_of_actors = num_of_actors;
	this.text = text;
}
public Show(String activity_name, Period period, double cost) {
	super(activity_name, period, cost);
}
@Override
public String toString() {
	return "Show [num_of_actors=" + num_of_actors + ", text=" + text + "]";
}
}
