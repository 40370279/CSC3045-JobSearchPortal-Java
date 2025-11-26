package dev.team16.filters;

import io.swagger.model.Course;

public class TestClass
{
    // Main method to demonstrate filtering
    public static void main(String[] args) 
    {
        // Create an instance of searchMethods
        CourseFilter search = new CourseFilter();

        // Example of filtering courses: remote, part-time, at least bachelor's degree, 0-50 hours
        Course[] filteredCourses = search.filterCourses(0, 50, "remote", "part_time", "bachelors_or_lvl_5");

        // Print filtered course listings
        System.out.println();
        System.out.println("Filtered Course Listings:");
        for (Course course : filteredCourses)
        {
            System.out.println("----------------------");
            System.out.println(course);
            System.out.println("----------------------");
        }
    }
}