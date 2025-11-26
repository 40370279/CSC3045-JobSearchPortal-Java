package TagSystem;

import java.util.List;

public class JobListing {
	private String title;
	private List<String> tags;
	private String description;
	private String company;
	private int hours;
	private List<String> contact;
	private List<String> required;//required skills
	
	public JobListing(String title, List<String> tags, List<String> required, String description, String company, int hours, List<String> contact) {
		this.title=title;
		this.tags=tags;
		this.description=description;
		this.company=company;
		this.hours=hours;
		this.contact=contact;
		this.required=required;
	}
	
	public String getTitle() {
		return title;
	}
	
	public List<String> getTags() {
		return tags;
	}
	
	public List<String> getRequiredSkills() {
		return required;
	}
	
	public String getDescription() {
		return description;
	}
	
	public String getCompany() {
		return company;
	}
	
	public int getHours() {
		return hours;
	}
	
	public List<String> getContact() {
		return contact;
	}
}
