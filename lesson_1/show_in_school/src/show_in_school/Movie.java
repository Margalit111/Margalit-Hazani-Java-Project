package show_in_school;
import java.io.File;
import java.io.IOException;

public class Movie extends Social_activity{
public String path;

@Override
public void play() {
	  try {
	        Runtime.getRuntime().exec("cmd /c start \"\" \"" + path + "\"");
	    } catch (Exception e) {
	        System.out.println("לא ניתן להפעיל את הקובץ");
	    }
}


public String getPath() {
	return path;
}

public void setPath(String path) {
	this.path = path;
}

public Movie(String activity_name, Period period, double cost, String path) {
	super(activity_name, period, cost);
	this.path = path;
}

public Movie(String activity_name, Period period, double cost) {
	super(activity_name, period, cost);
}

@Override
public String toString() {
	return "Movie [path=" + path + "]";
}
}
