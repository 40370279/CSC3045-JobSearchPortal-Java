package TagSystem;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class TestSearch {

	public static void main(String[] args) {
		SearchMethods search= new SearchMethods();
		System.out.println("Tags have no spaces use '-' intead of a space. Case doesn't matter.");
		System.out.println("Current tags in use are: 'hybrid', 'remote', 'in-person', 'experienced', 'entry','full-time','part-time'");
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter tags to search job listings by:");
		String input="";
		try {
			input = scanner.nextLine();
		}catch(NoSuchElementException e){
			input = "";
		}
		scanner.close();
		JobListing[] searchResult= search.searchJobs(input);
		if(searchResult.length==0) {
			System.out.println("No available jobs under these parameters");
		}else {
			for(int i=0;i<searchResult.length;i++) {
				System.out.println(searchResult[i].getTitle());
				System.out.println(searchResult[i].getCompany());
				System.out.println(searchResult[i].getDescription());
				System.out.println("Hours per week: " + searchResult[i].getHours());
				System.out.println(searchResult[i].getTags());
				System.out.println(searchResult[i].getContact());
				System.out.println(searchResult[i].getRequiredSkills());
				System.out.println();
				
			}
		}
		
		System.out.println("All training that is remote work");
		System.out.println();
		TrainingListing[] searchResultTrain= search.searchTraining("remote");
		if(searchResultTrain.length==0) {
			System.out.println("No available jobs under these parameters");
		}else {
			for(int i=0;i<searchResultTrain.length;i++) {
				System.out.println(searchResultTrain[i].getTitle());
				System.out.println(searchResultTrain[i].getCompany());
				System.out.println(searchResultTrain[i].getDescription());
				System.out.println("Hours per week: " + searchResultTrain[i].getHours());
				System.out.println(searchResultTrain[i].getTags());
				System.out.println(searchResultTrain[i].getContact());
				System.out.println(searchResultTrain[i].getRequiredSkills());
				System.out.println(searchResultTrain[i].getWeeks());
				System.out.println(searchResultTrain[i].getCost());
				System.out.println();
				
			}
		}
		
		System.out.println("Entry level jobs between 10 and 30 hours per week");
		System.out.println();
		searchResult= search.searchJobs("entry",10,30);
		if(searchResult.length==0) {
			System.out.println("No available jobs under these parameters");
		}else {
			for(int i=0;i<searchResult.length;i++) {
				System.out.println(searchResult[i].getTitle());
				System.out.println(searchResult[i].getCompany());
				System.out.println(searchResult[i].getDescription());
				System.out.println("Hours per week: " + searchResult[i].getHours());
				System.out.println(searchResult[i].getTags());
				System.out.println(searchResult[i].getContact());
				System.out.println(searchResult[i].getRequiredSkills());
				System.out.println();
				
			}
		}
	}
	
	
	



}
