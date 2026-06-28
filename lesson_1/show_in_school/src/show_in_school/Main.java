package show_in_school;

public class Main {

	public static void main(String[] args) {
		Social_activity[] activities = new Social_activity[3];
        activities[0] = new Movie("סרט חורף", Period.WINTER, 0, "C:\\MOV02215.avi");
        activities[1] = new Show("welcome",Period.SUMMER,1500,35,"blablabla");
        
        for (Social_activity a: activities) {
        	if(a!=null)
        		System.out.println(a);
        }
        
        for (Social_activity a : activities) {
            if (a != null) {
                a.play();
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    System.out.println("שגיאה בהשהיה");
                }
        
	}

}}}
