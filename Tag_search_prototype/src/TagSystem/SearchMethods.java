package TagSystem;

import java.util.ArrayList;
import java.util.List;

public class SearchMethods {
	private JobListing[] allJobs;
	private TrainingListing[] allTraining;
	
	public SearchMethods() {
		
	}
	
	public JobListing[] searchJobs(List<String> tags) {
		allJobs= getJobs();
		List<Integer> jobIndex= new ArrayList<>();
		for (int i=0;i<allJobs.length;i++) {
			if(jobContainsTags(allJobs[i],tags)) {
				jobIndex.add(i);
			}
		}
		JobListing[] result = new JobListing[jobIndex.size()];
		for (int i=0;i<jobIndex.size();i++) {
			result[i]=allJobs[jobIndex.get(i)];
		}
		return result;
	}
	
	public JobListing[] searchJobs(String tagString) {
		allJobs= getJobs();
		List<String> tags= getTags(tagString);
		JobListing[] allJobs= getJobs();
		List<Integer> jobIndex= new ArrayList<>();
		for (int i=0;i<allJobs.length;i++) {
			if(jobContainsTags(allJobs[i],tags)) {
				jobIndex.add(i);
			}
		}
		JobListing[] result = new JobListing[jobIndex.size()];
		for (int i=0;i<jobIndex.size();i++) {
			result[i]=allJobs[jobIndex.get(i)];
		}
		return result;
	}
	
	public JobListing[] searchJobs(List<String> tags, int fromHours, int toHours) {
		allJobs= getJobs();
		List<Integer> jobIndex= new ArrayList<>();
		for (int i=0;i<allJobs.length;i++) {
			if(jobContainsTags(allJobs[i],tags) && allJobs[i].getHours()>=fromHours && allJobs[i].getHours()<=toHours) {
				jobIndex.add(i);
			}
		}
		JobListing[] result = new JobListing[jobIndex.size()];
		for (int i=0;i<jobIndex.size();i++) {
			result[i]=allJobs[jobIndex.get(i)];
		}
		return result;
	}
	
	public JobListing[] searchJobs(String tagString, int fromHours, int toHours) {
		allJobs= getJobs();
		List<String> tags= getTags(tagString);
		List<Integer> jobIndex= new ArrayList<>();
		for (int i=0;i<allJobs.length;i++) {
			if(jobContainsTags(allJobs[i],tags) && allJobs[i].getHours()>=fromHours && allJobs[i].getHours()<=toHours) {
				jobIndex.add(i);
			}
		}
		JobListing[] result = new JobListing[jobIndex.size()];
		for (int i=0;i<jobIndex.size();i++) {
			result[i]=allJobs[jobIndex.get(i)];
		}
		return result;
	}
	
	public JobListing[] searchJobs(int fromHours, int toHours) {
		List<Integer> jobIndex= new ArrayList<>();
		for (int i=0;i<allJobs.length;i++) {
			if(allJobs[i].getHours()>=fromHours && allJobs[i].getHours()<=toHours) {
				jobIndex.add(i);
			}
		}
		JobListing[] result = new JobListing[jobIndex.size()];
		for (int i=0;i<jobIndex.size();i++) {
			result[i]=allJobs[jobIndex.get(i)];
		}
		return result;
	}
	
	public TrainingListing[] searchTraining(List<String> tags) {
		allTraining=getAllTraining();
		List<Integer> jobIndex= new ArrayList<>();
		for (int i=0;i<allTraining.length;i++) {
			if(jobContainsTags(allTraining[i],tags)) {
				jobIndex.add(i);
			}
		}
		TrainingListing[] result = new TrainingListing[jobIndex.size()];
		for (int i=0;i<jobIndex.size();i++) {
			result[i]=allTraining[jobIndex.get(i)];
		}
		return result;
	}
	
	public TrainingListing[] searchTraining(String tagString) {
		allTraining=getAllTraining();
		List<String> tags= getTags(tagString);
		List<Integer> jobIndex= new ArrayList<>();
		for (int i=0;i<allTraining.length;i++) {
			if(jobContainsTags(allTraining[i],tags)) {
				jobIndex.add(i);
			}
		}
		TrainingListing[] result = new TrainingListing[jobIndex.size()];
		for (int i=0;i<jobIndex.size();i++) {
			result[i]=allTraining[jobIndex.get(i)];
		}
		return result;
	}
	
	public TrainingListing[] searchTraining(List<String> tags, int fromHours, int toHours) {
		allTraining=getAllTraining();
		List<Integer> jobIndex= new ArrayList<>();
		for (int i=0;i<allTraining.length;i++) {
			if(jobContainsTags(allTraining[i],tags) && allTraining[i].getHours()>=fromHours && allTraining[i].getHours()<=toHours) {
				jobIndex.add(i);
			}
		}
		TrainingListing[] result = new TrainingListing[jobIndex.size()];
		for (int i=0;i<jobIndex.size();i++) {
			result[i]=allTraining[jobIndex.get(i)];
		}
		return result;
	}
	
	public TrainingListing[] searchTraining(String tagString, int fromHours, int toHours) {
		allTraining=getAllTraining();
		List<String> tags= getTags(tagString);
		List<Integer> jobIndex= new ArrayList<>();
		for (int i=0;i<allTraining.length;i++) {
			if(jobContainsTags(allTraining[i],tags) && allTraining[i].getHours()>=fromHours && allTraining[i].getHours()<=toHours) {
				jobIndex.add(i);
			}
		}
		TrainingListing[] result = new TrainingListing[jobIndex.size()];
		for (int i=0;i<jobIndex.size();i++) {
			result[i]=allTraining[jobIndex.get(i)];
		}
		return result;
	}
	
	public TrainingListing[] searchTraining(int fromHours, int toHours) {
		allTraining=getAllTraining();
		List<Integer> jobIndex= new ArrayList<>();
		for (int i=0;i<allTraining.length;i++) {
			if(allTraining[i].getHours()>=fromHours && allTraining[i].getHours()<=toHours) {
				jobIndex.add(i);
			}
		}
		TrainingListing[] result = new TrainingListing[jobIndex.size()];
		for (int i=0;i<jobIndex.size();i++) {
			result[i]=allTraining[jobIndex.get(i)];
		}
		return result;
	}
	
	private boolean jobContainsTag(JobListing job, String tag) {
		for (int i=0; i<job.getTags().size();i++) {
			String currentTag=job.getTags().get(i).toUpperCase();
			if (currentTag.equals(tag)) {
				return true;
			}
		}
		return false;
	}
	
	private boolean jobContainsTags(JobListing job, List<String> tags) {
		for(int i=0;i<tags.size();i++) {
			if (jobContainsTag(job,tags.get(i))==false) {
				return false;
			}
		}
		return true;
	}
	
	public List<String> getTags(String input) {
		List<String> tagList = new ArrayList<>();
		String currentTag="";
		for (int i=0;i<input.length();i++) {
			if(input.charAt(i) != ' ') {
				currentTag=currentTag+input.charAt(i);
				if (i==input.length()-1) {
					currentTag=currentTag.toUpperCase();
					tagList.add(currentTag);

				}
			}else {
				currentTag=currentTag.toUpperCase();
				tagList.add(currentTag);
				currentTag="";
			}
		}
		return tagList;
	}
	
	public JobListing[] getJobs() {
		JobListing[] jobList = new JobListing[10];
		List<String> contact= new ArrayList<>();
		contact.add("example@email.com");
		contact.add("+447888888888");
		List<String> requiredSkills= new ArrayList<>();
		requiredSkills.add("Teamwork");
		requiredSkills.add("Drive");
		List<String> a= new ArrayList<>();
		a.add("hybrid");
		a.add("entry");		
		a.add("full-time");		
		jobList[0]=new JobListing("Event Planner", a, requiredSkills, "You will help plan events", "Events ltd.",35, contact);
		List<String> b= new ArrayList<>();
		b.add("remote");
		b.add("experienced");
		b.add("full-time");
		jobList[1]=new JobListing("Software Engineer", b, requiredSkills, "You code things", "Software ltd.",40, contact);
		List<String> c= new ArrayList<>();
		c.add("in-person");
		c.add("entry");
		c.add("full-time");
		jobList[2]=new JobListing("Mechanic", c, requiredSkills, "You fix cars", "Car Repair ltd.",30, contact);
		List<String> d= new ArrayList<>();
		d.add("hybrid");
		d.add("entry");
		d.add("full-time");
		jobList[3]=new JobListing("Software Engineer", d, requiredSkills, "You code things", "Software ltd.",40, contact);
		List<String> e= new ArrayList<>();
		e.add("remote");
		e.add("experienced");
		e.add("part-time");
		jobList[4]=new JobListing("Graphic Designer", e, requiredSkills, "You design things", "Design ltd.",25, contact);
		List<String> f= new ArrayList<>();
		f.add("in-person");
		f.add("experienced");
		f.add("full-time");
		jobList[5]=new JobListing("Construction Worker", f, requiredSkills, "You build things", "Contruct ltd.",30, contact);
		List<String> g= new ArrayList<>();
		g.add("hybrid");
		g.add("entry");
		g.add("part-time");
		jobList[6]=new JobListing("Call Center Agent", g, requiredSkills, "You call people", "Call ltd.",35, contact);
		List<String> h= new ArrayList<>();
		h.add("remote");
		h.add("entry");
		h.add("part-time");
		jobList[7]=new JobListing("Data Entry Clerk", h, requiredSkills, "You enter data", "PaperWork ltd.",15, contact);
		List<String> i= new ArrayList<>();
		i.add("remote");
		i.add("entry");
		i.add("full-time");
		jobList[8]=new JobListing("Animator", i, requiredSkills, "You animate things", "Animated ltd.",35, contact);
		List<String> j= new ArrayList<>();
		j.add("remote");
		j.add("entry");
		j.add("full-time");
		jobList[9]=new JobListing("Virtual Assistant", j, requiredSkills, "You assist people", "PaperWork ltd.",40, contact);
		return jobList;
	}
	
	public TrainingListing[] getAllTraining() {
		TrainingListing[] trainingList=new TrainingListing[5];
		List<String> contact= new ArrayList<>();
		contact.add("example@email.com");
		contact.add("+447888888888");
		List<String> requiredSkills= new ArrayList<>();
		requiredSkills.add("Teamwork");
		requiredSkills.add("Drive");
		List<String> a = new ArrayList<>();
		a.add("remote");
		a.add("part-time");
		trainingList[0]= new TrainingListing("Sales Training Program",a,requiredSkills,"Learn about sales","Sales Solutions",20,contact,20.0,3);
		List<String> b = new ArrayList<>();
		b.add("in-person");
		b.add("part-time");
		trainingList[1]= new TrainingListing("Software development bootcamp",b,requiredSkills,"Learn about software","Software Solutions",15,contact,20.0,3);
		List<String>  c= new ArrayList<>();
		c.add("in-person");
		c.add("part-time");
		trainingList[2]= new TrainingListing("Customer Service Program",c,requiredSkills,"Learn about customer service","Talking ltd",10,contact,20.0,3);
		List<String> d = new ArrayList<>();
		d.add("in-person");
		d.add("part-time");
		trainingList[3]= new TrainingListing("Warehouse operations training",d,requiredSkills,"Learn about warehouse operations","Warehouse ltd",5,contact,20.0,3);
		List<String> e = new ArrayList<>();
		e.add("hybrid");
		e.add("part-time");
		trainingList[4]= new TrainingListing("Retail Management Training",e,requiredSkills,"Learn about retail management","Retail Solutions",10,contact,20.0,3);
		
		return trainingList;
	}
}
