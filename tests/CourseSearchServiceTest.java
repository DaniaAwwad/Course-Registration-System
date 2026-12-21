package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import models.Course;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import services.CourseSearchService;

class CourseSearchServiceTest {

    private CourseSearchService service;
    private List<Course> courses;

    @BeforeEach
    void setUp() {
        service = new CourseSearchService();

        courses = new ArrayList<>();
        courses.add(new Course("CS201", "Data Structures", 3, 2, "CS101"));
        courses.add(new Course("SE301", "Software Engineering", 3, 1, null));
        courses.add(new Course("DB201", "Database Systems", 3, 0, null));
    }

    @Test
    void tc01ShouldFindExistingCourseByCode() {
        Course result = service.searchByCourseCode(courses, "CS201");

        assertNotNull(result);
        assertEquals("CS201", result.getCourseCode());
    }

    @Test
    void tc02ShouldReturnNullForMissingCourse() {
        Course result = service.searchByCourseCode(courses, "XX999");

        assertNull(result);
    }

    @Test
    void tc03ShouldFindCourseRegardlessOfLetterCase() {
        Course result = service.searchByCourseCode(courses, "cs201");

        assertNotNull(result);
        assertEquals("CS201", result.getCourseCode());
    }

    @Test
    void tc04ShouldReturnNullForBlankCourseCode() {
        Course result = service.searchByCourseCode(courses, "  ");

        assertNull(result);
    }

    @Test
    void tc05ShouldReturnNullWhenCourseListIsNull() {
        Course result = service.searchByCourseCode(null, "CS201");

        assertNull(result);
    }

    @Test
    void tc06ShouldReturnOnlyCoursesWithAvailableSeats() {
        List<Course> available = service.getAvailableCourses(courses);

        assertEquals(2, available.size());
        assertEquals("CS201", available.get(0).getCourseCode());
        assertEquals("SE301", available.get(1).getCourseCode());
    }

    @Test
    void tc07ShouldReturnEmptyListWhenCourseListIsNull() {
        List<Course> available = service.getAvailableCourses(null);

        assertNotNull(available);
        assertTrue(available.isEmpty());
    }
}