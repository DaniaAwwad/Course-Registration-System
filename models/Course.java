
package models;

/**
 * Represents a course and manages its available seats.
 */
public class Course {
  private String courseCode;
  private String courseName;
  private int creditHours;
  private int maxSeats;
  private int availableSeats;
  private String prerequisiteCourseCode;

  /**
   * Creates a course with the provided details.
   *
   * @param courseCode the course code
   * @param courseName the course name
   * @param creditHours the number of credit hours
   * @param maxSeats the maximum number of seats
   * @param prerequisiteCourseCode the prerequisite course code
   * @throws IllegalArgumentException if the course details are invalid
   */
  public Course(
      String courseCode,
      String courseName,
      int creditHours,
      int maxSeats,
      String prerequisiteCourseCode) {

    if (courseCode == null || courseCode.trim().isEmpty()) {
      throw new IllegalArgumentException("Course code cannot be empty.");
    }

    if (courseName == null || courseName.trim().isEmpty()) {
      throw new IllegalArgumentException("Course name cannot be empty.");
    }

    if (creditHours <= 0) {
      throw new IllegalArgumentException("Credit hours must be greater than zero.");
    }

    if (maxSeats < 0) {
      throw new IllegalArgumentException("Maximum seats cannot be negative.");
    }

    this.courseCode = courseCode.trim();
    this.courseName = courseName.trim();
    this.creditHours = creditHours;
    this.maxSeats = maxSeats;
    this.availableSeats = maxSeats;

    this.prerequisiteCourseCode =
        prerequisiteCourseCode == null || prerequisiteCourseCode.trim().isEmpty()
            ? null
            : prerequisiteCourseCode.trim();
  }
  /**
   * Gets the course code.
   *
   * @return the course code
   */
  public String getCourseCode() {
    return courseCode;
  }

  /**
   * Gets the course name.
   *
   * @return the course name
   */
  public String getCourseName() {
    return courseName;
  }

  /**
   * Gets the number of credit hours.
   *
   * @return the number of credit hours
   */
  public int getCreditHours() {
    return creditHours;
  }
  /** @return the maximum number of seats */
  public int getMaxSeats() {
    return maxSeats;
  }

  /** @return the number of available seats */
  public int getAvailableSeats() {
    return availableSeats;
  }

  /** @return the prerequisite course code, or null if none exists */
  public String getPrerequisiteCourseCode() {
    return prerequisiteCourseCode;
  }

  /** @return true if at least one seat is available */
  public boolean hasAvailableSeats() {
    return availableSeats > 0;
  }

  /** Decreases the available seat count if possible. */
  public void decreaseAvailableSeats() {
    if (availableSeats > 0) {
      availableSeats--;
    }
  }

  /** Increases the available seat count without exceeding capacity. */
  public void increaseAvailableSeats() {
    if (availableSeats < maxSeats) {
      availableSeats++;
    }
  }

  /** @return a readable description of the course */
  @Override
  public String toString() {
    String prereq = (prerequisiteCourseCode == null
        || prerequisiteCourseCode.isEmpty())
        ? "None"
        : prerequisiteCourseCode;

    return courseCode + " - " + courseName + " (" + creditHours
        + " hrs | Seats: " + availableSeats + "/" + maxSeats
        + " | Prereq: " + prereq + ")";
  }
}
