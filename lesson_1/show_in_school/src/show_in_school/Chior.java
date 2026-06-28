package show_in_school;

public class Chior extends Social_activity{
public int num_of_singers;
public String sing_path;
public String sing_words;

@Override
public void play() {
	  try {
	        Runtime.getRuntime().exec("cmd /c start \"\" \"" + sing_path + "\"");
	    } catch (Exception e) {
	        System.out.println("לא ניתן להפעיל את הקובץ");
	    }
	  System.out.println(sing_words);
}

public int getNum_of_singers() {
	return num_of_singers;
}
public void setNum_of_singers(int num_of_singers) {
	this.num_of_singers = num_of_singers;
}
public String getSing_path() {
	return sing_path;
}
public void setSing_path(String sing_path) {
	this.sing_path = sing_path;
}
public String getSing_words() {
	return sing_words;
}
public void setSing_words(String sing_words) {
	this.sing_words = sing_words;
}
public Chior(String activity_name, Period period, double cost, int num_of_singers, String sing_path,
		String sing_words) {
	super(activity_name, period, cost);
	this.num_of_singers = num_of_singers;
	this.sing_path = sing_path;
	this.sing_words = sing_words;
}
public Chior(String activity_name, Period period, double cost) {
	super(activity_name, period, cost);
}
@Override
public String toString() {
	return "Chior [num_of_singers=" + num_of_singers + ", sing_path=" + sing_path + ", sing_words=" + sing_words + "]";
}
}
