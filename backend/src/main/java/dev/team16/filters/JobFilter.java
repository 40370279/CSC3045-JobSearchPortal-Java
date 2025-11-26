package dev.team16.filters;

import io.swagger.model.Job;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class JobFilter 
{
    // Array to hold all job listings
    private final Job[] allJobs;

    // Constructor initializes the job data
    public JobFilter() 
    {
        // Populates the `allJobs` array with mock data
        allJobs = getJobs();
    }

    /**
     * Filters jobs based on specified criteria.
     *
     * @param minHours   Minimum hours per week (inclusive)
     * @param maxHours   Maximum hours per week (inclusive)
     * @param workModel  Work mode (e.g., on_site, remote, hybrid)
     * @param type       Job type (e.g., part_time, full_time)
     * @param minAwards  Minimum award level (e.g., gcse_or_lvl_1, bachelors_or_lvl_5)
     * @return an array of jobs that match the specified criteria
     */
    public Job[] filterJobs(int minHours, int maxHours, String workModel, String type, String minAwards)
    {
        // List to store jobs that match the filter criteria
        List<Job> filteredJobs = new ArrayList<>();

        // Iterate over all job listings
        for (Job job : allJobs)
        {
            // Skip null elements in the array (to avoid NullPointerException)
            if (job == null) continue;

            // Apply filters: all conditions must be met for a job to be added
            if (minHours <= job.getHoursPerWeek() && job.getHoursPerWeek() <= maxHours && // Match hours range
                job.getWorkModel().toString().equalsIgnoreCase(workModel) &&           // Match work model
                job.getType().toString().equalsIgnoreCase(type) &&                   // Match job type
                meetsMinAwards(job.getExperienceNeeded(), minAwards))             // Match minimum award level
            {
                // Add the job to the list of filtered jobs
                filteredJobs.add(job);
            }
        }

        // Convert the filtered list back to an array and return it
        return filteredJobs.toArray(new Job[0]);
    }

    /**
     * Checks if the job's award level meets or exceeds the minimum award level required.
     *
     * @param jobAward   The job's minimum award level
     * @param minAwards  The required minimum award level
     * @return true if the job meets or exceeds the minimum award level, false otherwise
     */
    
    private boolean meetsMinAwards(Job.ExperienceNeededEnum jobAward, String minAwards)
    {
        // Define the hierarchy of award levels for comparison
        List<Job.ExperienceNeededEnum> awardHierarchy = Arrays.asList(
                Job.ExperienceNeededEnum.NONE,
                Job.ExperienceNeededEnum.GCSE_OR_LVL_1,
                Job.ExperienceNeededEnum.A_LEVEL_OR_LVL_3,
                Job.ExperienceNeededEnum.BACHELORS_OR_LVL_5,
                Job.ExperienceNeededEnum.MASTERS_OR_CHARTERED
        );

        // Get the index of the job award and the minimum required award
        int jobAwardIndex = awardHierarchy.indexOf(jobAward);
        int minAwardIndex = awardHierarchy.indexOf(Job.ExperienceNeededEnum.fromValue(minAwards));

        // Return true if the course's award level meets or exceeds the minimum required level
        return jobAwardIndex >= minAwardIndex;
    }

    /**
     * Generates mock data for testing.
     * @return an array of pre-defined job listings
     */
    public Job[] getJobs()
    {
        // Initialize the job array with 2 entries
        Job[] jobList = new Job[5];

        // Attributes for the first job (e.g., hybrid work mode, entry level, full-time)
        jobList[0] = new Job();
        jobList[0].setId(1);
        jobList[0].setEmployerId(60);
        jobList[0].setTitle("Event Planner");
        jobList[0].setDescription("Plan events for us");
        jobList[0].setWorkModel(Job.WorkModelEnum.HYBRID);
        jobList[0].setType(Job.TypeEnum.FULL_TIME);
        jobList[0].setExperienceNeeded(Job.ExperienceNeededEnum.GCSE_OR_LVL_1);
        jobList[0].setHoursPerWeek(40);
        jobList[0].setContactEmail("jobs@events.com");
        jobList[0].setContactName("Bobby Lee");
        jobList[0].setContactNumber("+447911111111");
        jobList[0].addLocationItem("123 Event Planning Lane");
        jobList[0].addLocationItem("Eventland");
        jobList[0].addLocationItem("BT9 123");

        jobList[1] = new Job();
        jobList[1].setId(2);
        jobList[1].setEmployerId(61);
        jobList[1].setTitle("Software Developer");
        jobList[1].setDescription("Develop software for us");
        jobList[1].setWorkModel(Job.WorkModelEnum.REMOTE);
        jobList[1].setType(Job.TypeEnum.PART_TIME);
        jobList[1].setExperienceNeeded(Job.ExperienceNeededEnum.BACHELORS_OR_LVL_5);
        jobList[1].setHoursPerWeek(20);
        jobList[1].setContactEmail("joetech@techcompany.com");
        jobList[1].setContactName("Joe Tech");
        jobList[1].setContactNumber("+4479578492384");
        jobList[1].addLocationItem("22 Software Lane");
        jobList[1].addLocationItem("Techland");
        jobList[1].addLocationItem("BT9 583");

        jobList[2] = new Job();
        jobList[2].setId(3);
        jobList[2].setEmployerId(62);
        jobList[2].setTitle("Manager");
        jobList[2].setDescription("Manage things for us");
        jobList[2].setWorkModel(Job.WorkModelEnum.ON_SITE);
        jobList[2].setType(Job.TypeEnum.FULL_TIME);
        jobList[2].setExperienceNeeded(Job.ExperienceNeededEnum.BACHELORS_OR_LVL_5);
        jobList[2].setHoursPerWeek(40);
        jobList[2].setContactEmail("managing@managecorp.com");
        jobList[2].setContactName("Manager Man");
        jobList[2].setContactNumber("+4479578492384");
        jobList[2].addLocationItem("64 Random Company Lane");
        jobList[2].addLocationItem("Companyville");
        jobList[2].addLocationItem("BT7 88D");

        jobList[3] = new Job();
        jobList[3].setId(4);
        jobList[3].setEmployerId(63);
        jobList[3].setTitle("Clown");
        jobList[3].setDescription("Be funny and get paid to scare children");
        jobList[3].setWorkModel(Job.WorkModelEnum.HYBRID);
        jobList[3].setType(Job.TypeEnum.FULL_TIME);
        jobList[3].setExperienceNeeded(Job.ExperienceNeededEnum.NONE);
        jobList[3].setHoursPerWeek(40);
        jobList[3].setContactEmail("clown@clownland.com");
        jobList[3].setContactName("Mr Clown");
        jobList[3].setContactNumber("+446731295873");
        jobList[3].addLocationItem("1 Circus Lane");
        jobList[3].addLocationItem("The Circus");
        jobList[3].addLocationItem("BT9 AB1");

        jobList[4] = new Job();
        jobList[4].setId(5);
        jobList[4].setEmployerId(64);
        jobList[4].setTitle("Footballer");
        jobList[4].setDescription("Play football for us");
        jobList[4].setWorkModel(Job.WorkModelEnum.ON_SITE);
        jobList[4].setType(Job.TypeEnum.PART_TIME);
        jobList[4].setExperienceNeeded(Job.ExperienceNeededEnum.GCSE_OR_LVL_1);
        jobList[4].setHoursPerWeek(30);
        jobList[4].setContactEmail("football@liverpoolfc.com");
        jobList[4].setContactName("Jonathan Pool");
        jobList[4].setContactNumber("+449057329853");
        jobList[4].addLocationItem("Football world");
        jobList[4].addLocationItem("Liverpool");
        jobList[4].addLocationItem("BT1 32A");

        // Return the array of job listings
        return jobList;
    }
}
