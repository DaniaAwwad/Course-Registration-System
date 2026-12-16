# Part 5 Execution Results

## JUnit 5

- **Execution date:** 2026-12-16
- **JUnit version:** 5.11.4
- **Tests found:** 8
- **Tests passed:** 8
- **Tests failed:** 0
- **Tests skipped:** 0
- **Console/report evidence:** `screenshots/junit-final-results.png`
- **Execution time:** 138 ms

All eight test cases executed successfully. No tests were skipped or failed.

## Checkstyle

- **Checkstyle version:** 10.21.2
- **Files analyzed:** 5 Java files across `models`, `services`, and `tests`.
- **Violations before fixes:** 12 warnings.
- **Fixes applied:**
  - Reformatted three lines exceeding the 120-character limit.
  - Replaced the wildcard static import with specific JUnit assertion imports.
  - Renamed eight test methods to follow the configured naming convention.
- **Violations after fixes:** 0 warnings.
- **XML report location:** Not generated. Checkstyle results were verified through console output.
- **Console evidence:** `screenshots/checkstyle-final.png`

The final Checkstyle audit completed without warnings.

## Problems found

| Problem | Evidence | Corrective action | Retest result |
|---|---|---|---|
| Long lines in Course.java | Checkstyle LineLength warnings | Reformatted two long lines | No warnings |
| Long line in RegistrationService.java | Checkstyle LineLength warning | Split the long print statement across multiple lines | No warnings |
| Wildcard static import | Checkstyle AvoidStarImport warning | Replaced wildcard import with specific assertion imports | No warnings |
| Test method naming convention | Eight Checkstyle MethodName warnings | Renamed all eight test methods using lower camel case | No warnings |

## Final Verification

- Java compilation completed successfully.
- All 8 JUnit tests passed.
- Checkstyle completed with 0 warnings.
- Final test execution time: 138 ms.