package TagSystem;

import java.util.List;

public class TrainingListing extends JobListing {
	private double cost;
	private int totalWeeks;
	
	public TrainingListing(String title, List<String> tags, List<String> required, String description, String company, int hours, List<String> contact, 
			double cost, int totalWeeks) {
		super(title,tags,required,description,company,hours,contact);
		this.cost=cost;
		this.totalWeeks=totalWeeks;
	}
	
	public double getCost() {
		return cost;
	}
	
	public int getWeeks() {
		return totalWeeks;
	}
}
