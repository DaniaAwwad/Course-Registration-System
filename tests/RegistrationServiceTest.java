
package tests;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import models.Course;
import models.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import services.RegistrationService;

class RegistrationServiceTest {

  private RegistrationService registrationService;
  private Student student;

  @BeforeEach
  void setUp() {
    registrationService = new RegistrationService();
    student = new Student("S1001", "Test Student");
  }

  @Test
  void tc01ShouldRegisterAvailableCourseSuccessfully() {
    Course course = new Course("CS301", "Java Programming", 3, 2, null);

    boolean result = registrationService.registerCourse(student, course);

    assertTrue(result, "A valid registration should succeed.");
    assertTrue(student.isRegisteredIn(course));
    assertEquals(3, student.getTotalRegisteredCreditHours());
    assertEquals(1, course.getAvailableSeats());
  }

  @Test
  void tc02ShouldRejectDuplicateRegistrationWithoutChangingState() {
    Course course = new Course("CS301", "Java Programming", 3, 2, null);
    assertTrue(registrationService.registerCourse(student, course));

    boolean result = registrationService.registerCourse(student, course);

    assertFalse(result, "Duplicate registration must be rejected.");
    assertEquals(1, student.getRegisteredCourses().size());
    assertEquals(3, student.getTotalRegisteredCreditHours());
    assertEquals(1, course.getAvailableSeats());
  }

  @Test
  void tc03ShouldRejectRegistrationWhenPrerequisiteIsNotCompleted() {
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
  void tc05ShouldRejectRegistrationWhenCourseHasNoAvailableSeats() {
    Course course = new Course("CS301", "Java Programming", 3, 0, null);

    boolean result = registrationService.registerCourse(student, course);

    assertFalse(result, "A full course must reject registration.");
    assertFalse(student.isRegisteredIn(course));
    assertEquals(0, student.getTotalRegisteredCreditHours());
    assertEquals(0, course.getAvailableSeats());
  }

  @Test
  void tc06ShouldRejectRegistrationThatExceedsEighteenCreditHours() {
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

  @Test
  void tc09ShouldPreventDirectDuplicateCourseAddition() {
    Course course = new Course("CS301", "Java Programming", 3, 2, null);

    student.addCourse(course);
    student.addCourse(course);

    assertEquals(1, student.getRegisteredCourses().size());
    assertEquals(3, student.getTotalRegisteredCreditHours());
  }

  @Test
  void tc10ShouldRejectEmptyStudentId() {
    assertThrows(IllegalArgumentException.class,
        () -> new Student("   ", "Test Student"));
  }

  @Test
  void tc11ShouldRejectEmptyStudentName() {
    assertThrows(IllegalArgumentException.class,
        () -> new Student("S1001", "   "));
  }

  @Test
  void tc12ShouldRejectEmptyCourseCode() {
    assertThrows(IllegalArgumentException.class,
        () -> new Course(" ", "Java Programming", 3, 20, null));
  }

  @Test
  void tc13ShouldRejectEmptyCourseName() {
    assertThrows(IllegalArgumentException.class,
        () -> new Course("CS301", " ", 3, 20, null));
  }

  @Test
  void tc14ShouldRejectZeroCreditHours() {
    assertThrows(IllegalArgumentException.class,
        () -> new Course("CS301", "Java Programming", 0, 20, null));
  }

  @Test
  void tc15ShouldRejectNegativeCreditHours() {
    assertThrows(IllegalArgumentException.class,
        () -> new Course("CS301", "Java Programming", -3, 20, null));
  }

  @Test
  void tc16ShouldRejectNegativeMaximumSeats() {
    assertThrows(IllegalArgumentException.class,
        () -> new Course("CS301", "Java Programming", 3, -1, null));
  }

  @Test
  void tc17ShouldNotDecreaseSeatsBelowZero() {
    Course course = new Course("CS301", "Java Programming", 3, 0, null);

    course.decreaseAvailableSeats();

    assertEquals(0, course.getAvailableSeats());
  }

  @Test
  void tc18ShouldNotIncreaseSeatsAboveMaximumCapacity() {
    Course course = new Course("CS301", "Java Programming", 3, 2, null);

    course.increaseAvailableSeats();

    assertEquals(2, course.getAvailableSeats());
  }

  @Test
  void tc19ShouldRejectNullStudentDuringRegistration() {
    Course course = new Course("CS301", "Java Programming", 3, 2, null);

    assertFalse(registrationService.registerCourse(null, course));
  }

  @Test
  void tc20ShouldRejectNullCourseDuringRegistration() {
    assertFalse(registrationService.registerCourse(student, null));
  }

  @Test
  void tc21ShouldRejectNullStudentDuringDrop() {
    Course course = new Course("CS301", "Java Programming", 3, 2, null);

    assertFalse(registrationService.dropCourse(null, course));
  }

  @Test
  void tc22ShouldHandleNullStudentWhenPrintingSchedule() {
    assertDoesNotThrow(() -> registrationService.printStudentSchedule(null));
  }

  @Test
  void tc23ShouldPreventDuplicateRegistrationUsingDifferentCourseObjects() {
    Course course1 = new Course("CS301", "Java Programming", 3, 30, null);
    Course course2 = new Course("CS301", "Java Programming", 3, 30, null);

    student.addCourse(course1);
    student.addCourse(course2);

    assertEquals(1, student.getRegisteredCourses().size());
    assertEquals(3, student.getTotalRegisteredCreditHours());
  }

  @Test
  void tc24ShouldRemoveCourseUsingDifferentCourseObject() {
    Course course1 = new Course("CS301", "Java Programming", 3, 30, null);
    Course course2 = new Course("CS301", "Java Programming", 3, 30, null);

    student.addCourse(course1);
    student.removeCourse(course2);

    assertEquals(0, student.getRegisteredCourses().size());
    assertEquals(0, student.getTotalRegisteredCreditHours());
  }

  @Test
  void tc25ShouldRecognizeCompletedCourseRegardlessOfLetterCase() {
    student.addCompletedCourse("CS301");

    assertTrue(student.hasCompletedCourse("cs301"));
  }

  @Test
  void tc26ShouldRejectEmptyCompletedCourseCode() {
    assertThrows(IllegalArgumentException.class,
        () -> student.addCompletedCourse("   "));
  }

  @Test
  void tc27ShouldRestoreSeatOnActualRegisteredCourseWhenDropping() {
    Course registeredCourse = new Course("CS301", "Java Programming", 3, 2, null);
    Course differentCourseObject = new Course("CS301", "Java Programming", 3, 30, null);

    assertTrue(registrationService.registerCourse(student, registeredCourse));

    boolean result = registrationService.dropCourse(student, differentCourseObject);

    assertTrue(result);
    assertEquals(0, student.getRegisteredCourses().size());
    assertEquals(0, student.getTotalRegisteredCreditHours());
    assertEquals(2, registeredCourse.getAvailableSeats());
    assertEquals(30, differentCourseObject.getAvailableSeats());
  }
}
