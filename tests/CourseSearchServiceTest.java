
package tests;

import java.util.ArrayList;
import java.util.List;
import models.Course;
import services.CourseSearchService;

public class CourseSearchServiceTest {

    public static void main(String[] args) {
        CourseSearchService service = new CourseSearchService();

        List<Course> courses = new ArrayList<>();
        courses.add(new Course("CS201", "Data Structures", 3, 2, "CS101"));
        courses.add(new Course("SE301", "Software Engineering", 3, 1, null));
        courses.add(new Course("DB201", "Database Systems", 3, 0, null));

        int passed = 0;
        int failed = 0;

        if (service.searchByCourseCode(courses, "CS201") != null) {
            passed++;
            System.out.println("TC01 PASSED: Course found.");
        } else {
            failed++;
            System.out.println("TC01 FAILED");
        }

        if (service.searchByCourseCode(courses, "XX999") == null) {
            passed++;
            System.out.println("TC02 PASSED: Missing course returns null.");
        } else {
            failed++;
            System.out.println("TC02 FAILED");
        }

        if (service.searchByCourseCode(courses, "cs201") != null) {
            passed++;
            System.out.println("TC03 PASSED: Case-insensitive search.");
        } else {
            failed++;
            System.out.println("TC03 FAILED");
        }

        if (service.searchByCourseCode(courses, "  ") == null) {
            passed++;
            System.out.println("TC04 PASSED: Blank code handled.");
        } else {
            failed++;
            System.out.println("TC04 FAILED");
        }

        if (service.searchByCourseCode(null, "CS201") == null) {
            passed++;
            System.out.println("TC05 PASSED: Null list handled.");
        } else {
            failed++;
            System.out.println("TC05 FAILED");
        }

        List<Course> available = service.getAvailableCourses(courses);

        if (available.size() == 2) {
            passed++;
            System.out.println("TC06 PASSED: Only available courses returned.");
        } else {
            failed++;
            System.out.println("TC06 FAILED");
        }

        if (service.getAvailableCourses(null).isEmpty()) {
            passed++;
            System.out.println("TC07 PASSED: Null list returns empty list.");
        } else {
            failed++;
            System.out.println("TC07 FAILED");
        }

        System.out.println("----------------------");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
