
package services;

import java.util.ArrayList;
import java.util.List;
import models.Course;

public class CourseSearchService {

    public Course searchByCourseCode(List<Course> courses, String courseCode) {
        if (courses == null || courseCode == null || courseCode.trim().isEmpty()) {
            return null;
        }

        for (Course course : courses) {
            if (course.getCourseCode().equalsIgnoreCase(courseCode.trim())) {
                return course;
            }
        }

        return null;
    }

    public List<Course> getAvailableCourses(List<Course> courses) {
        List<Course> availableCourses = new ArrayList<>();

        if (courses == null) {
            return availableCourses;
        }

        for (Course course : courses) {
            if (course.hasAvailableSeats()) {
                availableCourses.add(course);
            }
        }

        return availableCourses;
    }
}
