
package services;

import models.Course;
import models.Student;

/**
 * Handles course registration, dropping, and schedule display.
 */
public class RegistrationService {

  /**
   * Registers a student in a course after validating all requirements.
   *
   * @param student the student requesting registration
   * @param course the course to register in
   * @return true if registration succeeds
   */
  public boolean registerCourse(Student student, Course course) {
    if (student == null || course == null) {
      System.out.println("Error: Student and course cannot be null.");
      return false;
    }

    if (student.isRegisteredIn(course)) {
      System.out.println("Error: Already registered in " + course.getCourseCode());
      return false;
    }

    String prereq = course.getPrerequisiteCourseCode();
    if (prereq != null && !prereq.isEmpty()
        && !student.hasCompletedCourse(prereq)) {
      System.out.println("Error: Missing prerequisite (" + prereq
          + ") for " + course.getCourseCode());
      return false;
    }

    if (!course.hasAvailableSeats()) {
      System.out.println("Error: No available seats in " + course.getCourseCode());
      return false;
    }

    if (!student.canRegister(course.getCreditHours())) {
      System.out.println("Error: Exceeds maximum allowed credit hours (18 hrs).");
      return false;
    }

    student.addCourse(course);
    course.decreaseAvailableSeats();

    System.out.println("Success: Registered in " + course.getCourseCode()
        + " - " + course.getCourseName());
    return true;
  }

  /**
   * Drops a registered course and restores its available seat.
   *
   * @param student the student requesting the drop
   * @param course the course to drop
   * @return true if the course is dropped successfully
   */
  public boolean dropCourse(Student student, Course course) {
    if (student == null || course == null) {
      System.out.println("Error: Student and course cannot be null.");
      return false;
    }

    Course registeredCourse = null;

    for (Course currentCourse : student.getRegisteredCourses()) {
      if (currentCourse.getCourseCode()
          .equalsIgnoreCase(course.getCourseCode())) {
        registeredCourse = currentCourse;
        break;
      }
    }

    if (registeredCourse == null) {
      System.out.println("Error: You are not registered in " + course.getCourseCode());
      return false;
    }

    student.removeCourse(registeredCourse);
    registeredCourse.increaseAvailableSeats();

    System.out.println("Success: Dropped " + course.getCourseCode());
    return true;
  }

  /**
   * Prints the student's registered courses and total credit hours.
   *
   * @param student the student whose schedule will be displayed
   */
  public void printStudentSchedule(Student student) {
    if (student == null) {
      System.out.println("Error: Student cannot be null.");
      return;
    }

    System.out.println("\n--- Schedule for " + student.getFullName()
        + " (" + student.getStudentId() + ") ---");

    if (student.getRegisteredCourses().isEmpty()) {
      System.out.println("No courses registered yet.");
    } else {
      for (Course course : student.getRegisteredCourses()) {
        System.out.println("- " + course.getCourseCode() + ": "
            + course.getCourseName() + " ("
            + course.getCreditHours() + " hrs)");
      }
    }

    System.out.println("Total Registered Credit Hours: "
        + student.getTotalRegisteredCreditHours() + "/18\n");
  }
}
