
# Part 4 and Part 5 Execution Results

## Part 4 - Main Program Improvements

The main program was updated to connect the existing services and provide the missing menu functionality.

### Implemented Features

- Added support for adding multiple students.
- Added the ability to select the current student.
- Added course creation through the Administrator class.
- Prevented adding courses with duplicate course codes.
- Updated the available courses menu to display only courses with available seats.
- Added course search by course code using CourseSearchService.
- Added input validation to handle non-numeric menu entries.
- Updated registration and drop operations to use the selected student.

### Manual Verification

The following features were tested through the console:

- Adding a new student.
- Selecting a student.
- Adding a new course.
- Preventing duplicate course codes.
- Searching for an existing course.
- Handling invalid non-numeric menu input.
- Hiding full courses from the available courses list.
- Viewing the selected student's schedule.

## Part 5 - JUnit 5

- **Execution date:** 2026-12-21
- **JUnit version:** 5.11.4
- **Tests found:** 34
- **Tests passed:** 34
- **Tests failed:** 0
- **Tests skipped:** 0
- **Latest combined execution time:** 214 ms

### Test Classes

- `RegistrationServiceTest`: 27 tests passed.
- `CourseSearchServiceTest`: 7 tests passed.

### Console Evidence

- `screenshots/19-course-search-junit-tests.png`
- `screenshots/20-registration-junit-final-tests.png`
- `screenshots/22-junit-combined-final.png`
- `screenshots/24-junit-after-phase4.png`

All 34 JUnit tests passed successfully with no failures or skipped tests.

## Checkstyle

- **Checkstyle version:** 10.21.2
- **Files analyzed:** All Java source files in the project.
- **Final violations:** 0

### Console Evidence

- `screenshots/25-checkstyle-after-phase4.png`

The final Checkstyle audit completed successfully without reporting any violations.

## Problems Found and Corrective Actions

- Checkstyle formatting and naming issues identified during earlier checks were addressed.
- Wildcard static imports were replaced with specific JUnit assertion imports.
- The Course Search test class was converted from a standalone manual test program to JUnit 5 tests.
- The main menu was updated to connect existing services and support the missing features.

## Final Verification

- Java compilation completed successfully.
- The main program launched and its updated menu was tested.
- All 34 JUnit tests passed.
- No tests failed or were skipped.
- Checkstyle completed without violations across all Java files.
