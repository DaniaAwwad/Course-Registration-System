# Test Cases and Results

## Section 1: RegistrationServiceTest

This section documents the 27 test cases in `RegistrationServiceTest.java`.

| Test ID | Test Scenario | Expected Result | Actual Result | Status |
|---|---|---|---|---|
| TC01 | Successful course registration | Registration succeeds, credit hours increase by 3, and one seat is deducted. | Registration returned true. The student was registered, total credit hours became 3, and available seats decreased from 2 to 1. | PASSED |
| TC02 | Duplicate registration rejection | Duplicate registration is rejected without changing student data or available seats. | Registration returned false. The student remained registered in one course with 3 credit hours and 1 available seat. | PASSED |
| TC03 | Missing prerequisite rejection | Registration is rejected when the prerequisite has not been completed. | Registration returned false. The student was not registered, credit hours remained 0, and seats remained 2. | PASSED |
| TC04 | Completed prerequisite acceptance | Registration succeeds when the prerequisite is completed. | Registration returned true. The student was registered, credit hours became 3, and available seats decreased to 1. | PASSED |
| TC05 | Full course rejection | Registration is rejected when no seats are available. | Registration returned false. The student was not registered, credit hours remained 0, and available seats remained 0. | PASSED |
| TC06 | Credit hours limit validation | Registration is rejected if the total credit hours exceed 18. | Registration was rejected. The student retained 16 credit hours and the requested course was not added. | PASSED |
| TC07 | Drop registered course | The registered course is removed, credit hours decrease, and the seat is restored. | The course was successfully dropped. Credit hours returned to 0 and available seats increased to 2. | PASSED |
| TC08 | Drop unregistered course | Dropping a course that is not registered is rejected. | The operation returned false. Student data and available seats remained unchanged. | PASSED |
| TC09 | Prevent direct duplicate course addition | Adding the same course twice does not create duplicate entries. | Only one registered course was stored, and total credit hours remained 3. | PASSED |
| TC10 | Empty student ID validation | An IllegalArgumentException is thrown. | An IllegalArgumentException was thrown for an empty student ID. | PASSED |
| TC11 | Empty student name validation | An IllegalArgumentException is thrown. | An IllegalArgumentException was thrown for an empty student name. | PASSED |
| TC12 | Empty course code validation | An IllegalArgumentException is thrown. | An IllegalArgumentException was thrown for an empty course code. | PASSED |
| TC13 | Empty course name validation | An IllegalArgumentException is thrown. | An IllegalArgumentException was thrown for an empty course name. | PASSED |
| TC14 | Zero credit hours validation | An IllegalArgumentException is thrown. | An IllegalArgumentException was thrown when the course had zero credit hours. | PASSED |
| TC15 | Negative credit hours validation | An IllegalArgumentException is thrown. | An IllegalArgumentException was thrown when the course had negative credit hours. | PASSED |
| TC16 | Negative maximum seats validation | An IllegalArgumentException is thrown. | An IllegalArgumentException was thrown when the maximum seats value was negative. | PASSED |
| TC17 | Prevent negative available seats | Available seats must not decrease below zero. | Available seats remained 0 after attempting to decrease them. | PASSED |
| TC18 | Prevent seats exceeding maximum capacity | Available seats must not exceed maximum capacity. | Available seats remained at the maximum value of 2 after attempting to increase them. | PASSED |
| TC19 | Null student registration | Registration returns false when the student is null. | Registration returned false when a null student was provided. | PASSED |
| TC20 | Null course registration | Registration returns false when the course is null. | Registration returned false when a null course was provided. | PASSED |
| TC21 | Null student during course drop | Dropping a course returns false when the student is null. | The drop operation returned false for a null student. | PASSED |
| TC22 | Null student schedule handling | Printing the schedule with a null student does not throw an exception. | The operation completed without throwing an exception. | PASSED |
| TC23 | Duplicate registration using different course objects | The same course cannot be added twice using different objects with the same course code. | Only one course was stored, and total credit hours remained 3. | PASSED |
| TC24 | Remove course using a different course object | The registered course can be removed using another object representing the same course. | The registered course was removed successfully, and total credit hours became 0. | PASSED |
| TC25 | Case-insensitive completed course recognition | A completed course is recognized regardless of letter case. | The course was successfully recognized using a lowercase course code. | PASSED |
| TC26 | Empty completed course code validation | An IllegalArgumentException is thrown for an empty completed course code. | An IllegalArgumentException was thrown when an empty course code was added. | PASSED |
| TC27 | Restore seat on actual registered course | Dropping a course through another object restores the seat on the originally registered course. | The original course's available seats returned to 2, while the different course object remained at 30 seats. | PASSED |

## Section 2: CourseSearchServiceTest

This section documents the 7 test cases in `CourseSearchServiceTest.java`.

| Test ID | Test Scenario | Expected Result | Actual Result | Status |
|---|---|---|---|---|
| TC01 | Search for existing course | The matching course is returned. | The course CS201 was found successfully. | PASSED |
| TC02 | Search for missing course | Null is returned when the course does not exist. | The search returned null for the missing course XX999. | PASSED |
| TC03 | Case-insensitive search | The course is found regardless of letter case. | The course CS201 was found using the lowercase search code cs201. | PASSED |
| TC04 | Blank course code | Null is returned when the course code is blank. | The search returned null for a blank course code. | PASSED |
| TC05 | Null course list | Null is returned when the course list is null. | The search returned null when the course list was null. | PASSED |
| TC06 | Available courses filtering | Only courses with available seats are returned. | Two courses, CS201 and SE301, were returned. DB201 was excluded because it had no available seats. | PASSED |
| TC07 | Empty result for null course list | An empty list is returned when the course list is null. | The method returned a non-null empty list. | PASSED |

## Test Execution Summary

- **Total Tests:** 34
- **Passed:** 34
- **Failed:** 0
- **Skipped:** 0

### Conclusion

All 34 test cases executed successfully.

The RegistrationServiceTest class completed all 27 test cases successfully, covering course registration, prerequisites, duplicate registration, course dropping, credit hour limits, input validation, and seat management.

The CourseSearchServiceTest class completed all 7 test cases successfully, covering course searching, case-insensitive searches, invalid inputs, and available course filtering.

The test execution confirmed that all tested scenarios behaved as expected, with no failed or skipped tests.

### Execution Command

```bash
java -jar junit-platform-console-standalone-1.11.4.jar execute --class-path out --select-package tests --details=tree
```

### References

- [RegistrationServiceTest.java](https://github.com/DaniaAwwad/Course-Registration-System/blob/main/tests/RegistrationServiceTest.java)
- [CourseSearchServiceTest.java](https://github.com/DaniaAwwad/Course-Registration-System/blob/main/tests/CourseSearchServiceTest.java)