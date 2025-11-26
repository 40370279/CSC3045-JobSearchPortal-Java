package dev.team16.filters;

import io.swagger.model.Course;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CourseFilter 
{
    // Array to hold all course listings
    private final Course[] allCourses;

    // Constructor initializes the course data
    public CourseFilter() 
    {
        // Populates the `allCourses` array with mock data
        allCourses = getCourses();
    }

    /**
     * Filters courses based on specified criteria.
     *
     * @param minHours   Minimum hours per week (inclusive)
     * @param maxHours   Maximum hours per week (inclusive)
     * @param learningMode  Learning mode (e.g., on_site, remote, hybrid)
     * @param type       Course type (e.g., part_time, full_time)
     * @param minAwards  Minimum award level (e.g., gcse_or_lvl_1, bachelors_or_lvl_5)
     * @return an array of courses that match the specified criteria
     */
    public Course[] filterCourses(int minHours, int maxHours, String learningMode, String type, String minAwards)
    {
        // List to store courses that match the filter criteria
        List<Course> filteredCourses = new ArrayList<>();

        // Iterate over all course listings
        for (Course course : allCourses)
        {
            // Skip null elements in the array (to avoid NullPointerException)
            if (course == null) continue;

            // Apply filters: all conditions must be met for a course to be added
            if (minHours <= course.getHoursPerWeek() && course.getHoursPerWeek() <= maxHours && // Match hours range
                course.getWorkModel().toString().equalsIgnoreCase(learningMode) &&        // Match work model
                course.getType().toString().equalsIgnoreCase(type) &&                       // Match course type
                meetsMinAwards(course.getExperienceNeeded(), minAwards))                 // Match minimum award level
            {
                // Add the course to the list of filtered courses
                filteredCourses.add(course);
            }
        }

        // Convert the filtered list back to an array and return it
        return filteredCourses.toArray(new Course[0]);
    }

    /**
     * Checks if the course's award level meets or exceeds the minimum award level required.
     *
     * @param courseAward   The course's minimum award level
     * @param minAwards     The required minimum award level
     * @return true if the course meets or exceeds the minimum award level, false otherwise
     */
    private boolean meetsMinAwards(Course.ExperienceNeededEnum courseAward, String minAwards)
    {
        // Define the hierarchy of award levels for comparison
        List<Course.ExperienceNeededEnum> awardHierarchy = Arrays.asList(
                Course.ExperienceNeededEnum.NONE,
                Course.ExperienceNeededEnum.GCSE_OR_LVL_1,
                Course.ExperienceNeededEnum.A_LEVEL_OR_LVL_3,
                Course.ExperienceNeededEnum.BACHELORS_OR_LVL_5,
                Course.ExperienceNeededEnum.MASTERS_OR_CHARTERED
        );

        // Get the index of the course award and the minimum required award
        int courseAwardIndex = awardHierarchy.indexOf(courseAward);
        int minAwardIndex = awardHierarchy.indexOf(Course.ExperienceNeededEnum.fromValue(minAwards));

        // Return true if the course's award level meets or exceeds the minimum required level
        return courseAwardIndex >= minAwardIndex;
    }

    /**
     * Generates mock data for testing.
     * @return an array of pre-defined course listings
     */
    public Course[] getCourses()
    {
        // Initialize the course array with 5 entries
        Course[] courseList = new Course[5];

        // Attributes for the first course
        courseList[0] = new Course();
        courseList[0].setId(1);
        courseList[0].setTrainerId(30);
        courseList[0].setName("Event Planner Course");
        courseList[0].setDescription("Learn to plan events");
        courseList[0].setWorkModel(Course.WorkModelEnum.HYBRID);
        courseList[0].setType(Course.TypeEnum.FULL_TIME);
        courseList[0].setExperienceNeeded(Course.ExperienceNeededEnum.GCSE_OR_LVL_1);
        courseList[0].setHoursPerWeek(40);
        courseList[0].setContactEmail("learnplanner@events.com");
        courseList[0].setContactName("Bobby Lee");
        courseList[0].setContactNumber("+447911111111");
        courseList[0].addLocationItem("123 Event Planning Lane");
        courseList[0].addLocationItem("Eventland");
        courseList[0].addLocationItem("BT9 123");

        // Attributes for the second course
        courseList[1] = new Course();
        courseList[1].setId(2);
        courseList[1].setTrainerId(30);
        courseList[1].setName("Software Developer Course");
        courseList[1].setDescription("Learn how to develop software applications");
        courseList[1].setWorkModel(Course.WorkModelEnum.REMOTE);
        courseList[1].setType(Course.TypeEnum.PART_TIME);
        courseList[1].setExperienceNeeded(Course.ExperienceNeededEnum.BACHELORS_OR_LVL_5);
        courseList[1].setHoursPerWeek(20);
        courseList[1].setContactEmail("learncompooter@techcorp.com");
        courseList[1].setContactName("Bob Lyndsey");
        courseList[1].setContactNumber("+447922222222");
        courseList[1].addLocationItem("The Computer Building");
        courseList[1].addLocationItem("Computingshire");
        courseList[1].addLocationItem("BT9 5YL");

        // Attributes for the third course
        courseList[2] = new Course();
        courseList[2].setId(3);
        courseList[2].setTrainerId(31);
        courseList[2].setName("Manager Course");
        courseList[2].setDescription("Learn to manage things");
        courseList[2].setWorkModel(Course.WorkModelEnum.REMOTE);
        courseList[2].setType(Course.TypeEnum.PART_TIME);
        courseList[2].setExperienceNeeded(Course.ExperienceNeededEnum.BACHELORS_OR_LVL_5);
        courseList[2].setHoursPerWeek(20);
        courseList[2].setContactEmail("learnrecruitment@managecorp.com");
        courseList[2].setContactName("Charlie Purple");
        courseList[2].setContactNumber("+447933333333");
        courseList[2].addLocationItem("Managerial Mansion");
        courseList[2].addLocationItem("Companyworld");
        courseList[2].addLocationItem("BT7 A11");

        // Attributes for the fourth course
        courseList[3] = new Course();
        courseList[3].setId(4);
        courseList[3].setTrainerId(31);
        courseList[3].setName("Clown Course");
        courseList[3].setDescription("Learn to be funny");
        courseList[3].setWorkModel(Course.WorkModelEnum.HYBRID);
        courseList[3].setType(Course.TypeEnum.FULL_TIME);
        courseList[3].setExperienceNeeded(Course.ExperienceNeededEnum.NONE);
        courseList[3].setHoursPerWeek(35);
        courseList[3].setContactEmail("learnfunny@clowncorp.com");
        courseList[3].setContactName("Snow White");
        courseList[3].setContactNumber("+447944444444");
        courseList[3].addLocationItem("Tent 1");
        courseList[3].addLocationItem("The Circus");
        courseList[3].addLocationItem("BT9 6DA");

        // Attributes for the fifth course
        courseList[4] = new Course();
        courseList[4].setId(5);
        courseList[4].setTrainerId(31);
        courseList[4].setName("Footballer Course");
        courseList[4].setDescription("Learn to play football");
        courseList[4].setWorkModel(Course.WorkModelEnum.ON_SITE);
        courseList[4].setType(Course.TypeEnum.PART_TIME);
        courseList[4].setExperienceNeeded(Course.ExperienceNeededEnum.GCSE_OR_LVL_1);
        courseList[4].setHoursPerWeek(30);
        courseList[4].setContactEmail("learnfootball@liverpoolfc.com");
        courseList[4].setContactName("Billy Black");
        courseList[4].setContactNumber("+447944444444");
        courseList[4].addLocationItem("Liverpool F.C. Stadium idk i dont watch football");
        courseList[4].addLocationItem("England probably");
        courseList[4].addLocationItem("SW1A 2AA");

        // Return the array of course listings
        return courseList;
    }

}
