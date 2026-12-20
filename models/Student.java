
package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a student and manages registered and completed courses.
 */
public class Student {
  private String studentId;
  private String fullName;
  private int totalRegisteredCreditHours;
  private List<Course> registeredCourses;
  private List<String> completedCourseCodes;

  /**
   * Creates a student with a valid ID and full name.
   *
   * @param studentId the student's ID
   * @param fullName the student's full name
   * @throws IllegalArgumentException if either value is empty
   */
  public Student(String studentId, String fullName) {
    if (studentId == null || studentId.trim().isEmpty()) {
      throw new IllegalArgumentException("Student ID cannot be empty.");
    }

    if (fullName == null || fullName.trim().isEmpty()) {
      throw new IllegalArgumentException("Student name cannot be empty.");
    }

    this.studentId = studentId.trim();
    this.fullName = fullName.trim();
    this.totalRegisteredCreditHours = 0;
    this.registeredCourses = new ArrayList<>();
    this.completedCourseCodes = new ArrayList<>();
  }

   /**
   * Gets the student's ID.
   *
   * @return the student's ID
   */
  public String getStudentId() {
    return studentId;
  }

  /**
   * Gets the student's full name.
   *
   * @return the student's full name
   */
  public String getFullName() {
    return fullName;
  }

  /**
   * Gets the total registered credit hours.
   *
   * @return the total registered credit hours
   */
  public int getTotalRegisteredCreditHours() {
    return totalRegisteredCreditHours;
  }

  /**
   * Gets the registered courses.
   *
   * @return an unmodifiable list of registered courses
   */
  public List<Course> getRegisteredCourses() {
    return Collections.unmodifiableList(registeredCourses);
  }

  /**
   * Adds a completed course.
   *
   * @param courseCode the completed course code
   * @throws IllegalArgumentException if the code is empty
   */
  public void addCompletedCourse(String courseCode) {
    if (courseCode == null || courseCode.trim().isEmpty()) {
      throw new IllegalArgumentException("Course code cannot be empty.");
    }

    if (!hasCompletedCourse(courseCode)) {
      completedCourseCodes.add(courseCode.trim());
    }
  }

  /**
   * Checks whether the student completed a course.
   *
   * @param courseCode the course code to check
   * @return true if the course was completed
   */
  public boolean hasCompletedCourse(String courseCode) {
    if (courseCode == null || courseCode.trim().isEmpty()) {
      return false;
    }

    for (String completedCode : completedCourseCodes) {
      if (completedCode.equalsIgnoreCase(courseCode.trim())) {
        return true;
      }
    }

    return false;
  }

  /**
   * Checks whether registering a course stays within the 18-hour limit.
   *
   * @param courseCreditHours the course credit hours
   * @return true if the student can register
   */
  public boolean canRegister(int courseCreditHours) {
    return totalRegisteredCreditHours + courseCreditHours <= 18;
  }

  /**
   * Checks whether a course is already registered.
   *
   * @param course the course to check
   * @return true if a course with the same code is registered
   */
  public boolean isRegisteredIn(Course course) {
    if (course == null) {
      return false;
    }

    for (Course registeredCourse : registeredCourses) {
      if (registeredCourse.getCourseCode()
          .equalsIgnoreCase(course.getCourseCode())) {
        return true;
      }
    }

    return false;
  }

  /**
   * Adds a course to the student's registration.
   *
   * @param course the course to add
   * @throws IllegalArgumentException if the course is null
   */
  public void addCourse(Course course) {
    if (course == null) {
      throw new IllegalArgumentException("Course cannot be null.");
    }

    if (isRegisteredIn(course)) {
      return;
    }

    registeredCourses.add(course);
    totalRegisteredCreditHours += course.getCreditHours();
  }

  /**
   * Removes a registered course using its course code.
   *
   * @param course the course to remove
   */
  public void removeCourse(Course course) {
    if (course == null) {
      return;
    }

    for (int i = 0; i < registeredCourses.size(); i++) {
      if (registeredCourses.get(i).getCourseCode()
          .equalsIgnoreCase(course.getCourseCode())) {
        Course removedCourse = registeredCourses.remove(i);
        totalRegisteredCreditHours -= removedCourse.getCreditHours();
        return;
      }
    }
  }
}
