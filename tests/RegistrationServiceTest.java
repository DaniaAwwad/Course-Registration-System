package tests;

import models.Course;
import models.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import services.RegistrationService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RegistrationServiceTest {

    private RegistrationService registrationService;
    private Student student;

    @BeforeEach
    void setUp() {
        registrationService = new RegistrationService();
        student = new Student("S1001", "Test Student");
    }

    @Test
    void tc01ShouldRegisterAvailableCourseSuccessfully () {
        Course course = new Course("CS301", "Java Programming", 3, 2, null);

        boolean result = registrationService.registerCourse(student, course);

        assertTrue(result, "A valid registration should succeed.");
        assertTrue(student.isRegisteredIn(course));
        assertEquals(3, student.getTotalRegisteredCreditHours());
        assertEquals(1, course.getAvailableSeats());
    }

    @Test
    void tc02ShouldRejectDuplicateRegistrationWithoutChangingState () {
        Course course = new Course("CS301", "Java Programming", 3, 2, null);
        assertTrue(registrationService.registerCourse(student, course));

        boolean result = registrationService.registerCourse(student, course);

        assertFalse(result, "Duplicate registration must be rejected.");
        assertEquals(1, student.getRegisteredCourses().size());
        assertEquals(3, student.getTotalRegisteredCreditHours());
        assertEquals(1, course.getAvailableSeats());
    }

    @Test
    void tc03ShouldRejectRegistrationWhenPrerequisiteIsNotCompleted () {
        Course course = new Course("CS301", "Advanced Java", 3, 2, "CS201");

        boolean result = registrationService.registerCourse(student, course);

        assertFalse(result, "Registration without the prerequisite must be rejected.");
        assertFalse(student.isRegisteredIn(course));
        assertEquals(0, student.getTotalRegisteredCreditHours());
        assertEquals(2, course.getAvailableSeats());
    }

    @Test
    void tc04ShouldAllowRegistrationWhenPrerequisiteIsCompleted() {
        student.addCompletedCourse("CS201");
        Course course = new Course("CS301", "Advanced Java", 3, 2, "CS201");

        boolean result = registrationService.registerCourse(student, course);

        assertTrue(result, "Registration should succeed when the prerequisite is completed.");
        assertTrue(student.isRegisteredIn(course));
        assertEquals(3, student.getTotalRegisteredCreditHours());
        assertEquals(1, course.getAvailableSeats());
    }

    @Test
    void tc05ShouldRejectRegistrationWhenCourseHasNoAvailableSeats () {
        Course course = new Course("CS301", "Java Programming", 3, 0, null);

        boolean result = registrationService.registerCourse(student, course);

        assertFalse(result, "A full course must reject registration.");
        assertFalse(student.isRegisteredIn(course));
        assertEquals(0, student.getTotalRegisteredCreditHours());
        assertEquals(0, course.getAvailableSeats());
    }

    @Test
    void tc06ShouldRejectRegistrationThatExceedsEighteenCreditHours () {
        student.addCourse(new Course("C101", "Course 1", 4, 10, null));
        student.addCourse(new Course("C102", "Course 2", 4, 10, null));
        student.addCourse(new Course("C103", "Course 3", 4, 10, null));
        student.addCourse(new Course("C104", "Course 4", 4, 10, null));

        Course requestedCourse = new Course("CS301", "Advanced Java", 3, 2, null);

        boolean result = registrationService.registerCourse(student, requestedCourse);

        assertFalse(result, "Registration that increases the total to 19 hours must be rejected.");
        assertEquals(16, student.getTotalRegisteredCreditHours());
        assertFalse(student.isRegisteredIn(requestedCourse));
        assertEquals(2, requestedCourse.getAvailableSeats());
    }

    @Test
    void tc07ShouldDropRegisteredCourseAndRestoreSeat() {
        Course course = new Course("CS301", "Java Programming", 3, 2, null);
        assertTrue(registrationService.registerCourse(student, course));
        assertEquals(1, course.getAvailableSeats());

        boolean result = registrationService.dropCourse(student, course);

        assertTrue(result, "A registered course should be dropped successfully.");
        assertFalse(student.isRegisteredIn(course));
        assertEquals(0, student.getTotalRegisteredCreditHours());
        assertEquals(2, course.getAvailableSeats());
    }

    @Test
    void tc08ShouldRejectDroppingCourseNotRegisteredByStudent() {
        Course course = new Course("CS301", "Java Programming", 3, 2, null);

        boolean result = registrationService.dropCourse(student, course);

        assertFalse(result, "Dropping a course that is not registered must be rejected.");
        assertFalse(student.isRegisteredIn(course));
        assertEquals(0, student.getTotalRegisteredCreditHours());
        assertEquals(2, course.getAvailableSeats());
    }
}
