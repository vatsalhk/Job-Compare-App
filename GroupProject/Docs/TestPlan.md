# Test Plan

**Author**: Team080

---

## 1 Testing Strategy

### 1.1 Overall Strategy

Our testing approach encompasses unit, integration, system, and regression testing, **and includes both automated and manual** test activities:

- **Unit Testing**: Each class and method will be tested in isolation using a unit testing framework (e.g., JUnit). Developers will write and execute these tests (often automated).
- **Integration Testing**: After unit tests pass, we integrate multiple components (e.g., `JobManager` with `AppDatabase`, `SettingsManager` with `AppDatabase`) to ensure they function correctly together. This can involve both automated test suites and some **manual** verification if the integration includes UI or complex workflows.
- **System Testing**: End-to-end scenarios will be verified to confirm the entire application works as expected (e.g., from starting the main application to adding and comparing jobs). This will be partially automated (e.g., using test scripts) and partially **manual** to validate the user interface and overall user experience.
- **Regression Testing**: Whenever new features are added or existing features are modified, we will re-run existing tests (unit, integration, and system) to ensure previously working functionality remains stable. This includes rerunning relevant manual checks if they cover critical user flows or UI elements.

### 1.2 Test Selection

We will use a combination of **black-box** (focusing on input-output behavior and user scenarios) and **white-box** techniques (covering code branches, logic paths, and edge conditions). Specifically:

- **Unit Tests (White-box)**: We will employ white-box techniques for each class and method to achieve high code coverage (e.g., branch coverage, statement coverage).
- **Integration and System Tests (Black-box & Manual Testing)**:
  - **Black-box** tests will validate functionality based on requirements and user stories, focusing on inputs/outputs, expected behaviors, and error handling.
  - **Manual** exploratory testing will also be performed for UI/UX aspects, complex workflows, and to catch any issues not covered by automated tests.
- **User Acceptance Tests (Manual)**: Stakeholders or end-users will perform acceptance testing to ensure the software meets real-world needs and usability standards.

### 1.3 Adequacy Criterion

We aim for:

- **Functional Coverage**: All functional requirements (e.g., ability to add/edit/delete jobs, compare jobs, manage settings) are tested.
- **Structural Coverage**: Achieve at least 80% line and branch coverage in unit tests.

### 1.4 Bug Tracking

All bugs and enhancement requests will be logged in a shared issue-tracking system (e.g., GitHub Issues). Each issue will include:

- A unique identifier
- Steps to reproduce
- Expected vs. actual behavior
- Severity and priority
- Status (Open, In Progress, Resolved, Closed)

### 1.5 Technology

We will use:

- **JUnit** (or similar) for unit tests.
- **Mocking frameworks** (e.g., Mockito) to simulate dependencies.
- **Integration Testing** with a test database configurations - implemented in SQLite, Automated integration or system scripts if time permits.
- **Manual testing** for user interface, exploratory scenarios, and user acceptance.

---

## 2 Test Cases

### Unit Test

Below is the test case matrix, organized by class. Each table row corresponds to one method in the class.

### 2.1 Class: `JobComparisonApp`

| Test Case ID | Method    | Purpose                                                             | Steps                                                                                                         | Expected Result                                                             | Actual Result | Pass/Fail | Additional Info |
| ------------ | --------- | ------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------- | ------------- | --------- | --------------- |
| JCA-1        | `main()`  | Verify that the application starts without errors and launches menu | 1. Run the `main()` method<br>2. Observe if any exceptions are thrown<br>3. Check if MainMenu is displayed    | Application starts successfully and displays the main menu                  | TBD           | TBD       |                 |
| JCA-2        | `start()` | Confirm that the application triggers the correct initialization    | 1. Call `start()` from within main or testing framework<br>2. Verify initialization sequences (e.g., DB load) | Successful initialization of resources (DB, managers), no exceptions thrown | TBD           | TBD       |                 |

### 2.2 Class: `MainMenu`

| Test Case ID | Method          | Purpose                                                                     | Steps                                                                               | Expected Result                                                       | Actual Result | Pass/Fail | Additional Info |
| ------------ | --------------- | --------------------------------------------------------------------------- | ----------------------------------------------------------------------------------- | --------------------------------------------------------------------- | ------------- | --------- | --------------- |
| MM-1         | `displayMenu()` | Ensure that the main menu is displayed correctly and user options are valid | 1. Invoke `displayMenu()`<br>2. Check console/UI output<br>3. Validate menu options | Menu prints valid options (e.g., manage jobs, settings, compare jobs) | TBD           | TBD       |                 |

### 2.3 Class: `JobManager`

| Test Case ID | Method        | Purpose                                               | Steps                                                                                                   | Expected Result                                               | Actual Result | Pass/Fail | Additional Info |
| ------------ | ------------- | ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------- | ------------- | --------- | --------------- |
| JM-1         | `addJob()`    | Verify a new job is added correctly to the data layer | 1. Create a `Job` object<br>2. Call `addJob(job)`<br>3. Check in DB/Job list if job is added            | The job is successfully stored in the database                | TBD           | TBD       |                 |
| JM-2         | `editJob()`   | Check that an existing job is updated properly        | 1. Retrieve an existing job<br>2. Modify fields<br>3. Call `editJob(updatedJob)`<br>4. Validate changes | The job record is updated to reflect new data in the database | TBD           | TBD       |                 |
| JM-3         | `deleteJob()` | Ensure a job is deleted from the data layer correctly | 1. Retrieve an existing job<br>2. Call `deleteJob(job)`<br>3. Verify it is removed from DB/list         | The job is no longer present in the database                  | TBD           | TBD       |                 |
| JM-4         | `getJobs()`   | Verify retrieval of all jobs from the data layer      | 1. Call `getJobs()`<br>2. Inspect the returned list<br>3. Compare against expected DB results           | All jobs stored in DB are returned correctly                  | TBD           | TBD       |                 |

### 2.4 Class: `SettingsManager`

| Test Case ID | Method         | Purpose                                                   | Steps                                                                                                 | Expected Result                                                        | Actual Result | Pass/Fail | Additional Info |
| ------------ | -------------- | --------------------------------------------------------- | ----------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------- | ------------- | --------- | --------------- |
| SM-1         | `setWeights()` | Validate that weights for comparison are stored correctly | 1. Define new weight values<br>2. Call `setWeights(newWeights)`<br>3. Check the stored settings in DB | New weights are saved in the database, available for future operations | TBD           | TBD       |                 |
| SM-2         | `getWeights()` | Ensure retrieval of stored weights works correctly        | 1. Call `getWeights()`<br>2. Compare returned data with expected (e.g., previously set values)        | The correct weights are returned from the settings storage             | TBD           | TBD       |                 |

### 2.5 Class: `ComparisonManager`

| Test Case ID | Method          | Purpose                                                                          | Steps                                                                                                                      | Expected Result                                                          | Actual Result | Pass/Fail | Additional Info |
| ------------ | --------------- | -------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------ | ------------- | --------- | --------------- |
| CM-1         | `compareJobs()` | Validate comparison logic between two or more jobs based on the current settings | 1. Provide two jobs with different attributes<br>2. Call `compareJobs()`<br>3. Verify the returned comparison result/logic | A correct comparison result indicating which job ranks better and why    | TBD           | TBD       |                 |
| CM-2         | `rankJobs()`    | Ensure the ranking function correctly orders a list of jobs                      | 1. Create multiple jobs<br>2. Call `rankJobs(jobList)`<br>3. Verify the ordering matches the expected ranking              | The list of jobs is sorted in the correct order based on computed scores | TBD           | TBD       |                 |

### 2.6 Class: `Job`

| Test Case ID | Method                       | Purpose                                                            | Steps                                                                              | Expected Result                                        | Actual Result | Pass/Fail | Additional Info |
| ------------ | ---------------------------- | ------------------------------------------------------------------ | ---------------------------------------------------------------------------------- | ------------------------------------------------------ | ------------- | --------- | --------------- |
| J-1          | `getAYS()`                   | Verify correct calculation of annual total salary (if this is AYS) | 1. Set `yearlySalary` in a `Job` object<br>2. Call `getAYS()`                      | Returns correct annual salary based on job fields      | TBD           | TBD       |                 |
| J-2          | `getAYB()`                   | Validate calculation of annual total bonus (if this is AYB)        | 1. Set `yearlyBonus` in a `Job` object<br>2. Call `getAYB()`                       | Returns correct bonus amount                           | TBD           | TBD       |                 |
| J-3          | `calculateHealthInsurance()` | Ensure health insurance cost/benefit is computed properly          | 1. Set `healthInsurance` in a `Job` object<br>2. Call method<br>3. Validate result | Returns the correct insurance amount or coverage value | TBD           | TBD       |                 |

### 2.7 Class: `JobOffer`

_(Inherits from `Job`. If there are no additional methods, this class relies on `Job` methods.)_

| Test Case ID | Method/Feature       | Purpose                                                          | Steps                                                                     | Expected Result                                  | Actual Result | Pass/Fail | Additional Info |
| ------------ | -------------------- | ---------------------------------------------------------------- | ------------------------------------------------------------------------- | ------------------------------------------------ | ------------- | --------- | --------------- |
| JO-1         | Inheritance of `Job` | Confirm that `JobOffer` inherits and uses `Job` methods properly | 1. Instantiate `JobOffer`<br>2. Call inherited methods (e.g., `getAYS()`) | `JobOffer` behaves as a `Job` for common methods | TBD           | TBD       |                 |

### 2.8 Class: `ComparisonSettings`

_(This class has attributes but no defined methods besides possibly constructors.)_

| Test Case ID | Method/Feature   | Purpose                                                                      | Steps                                                                                                                             | Expected Result                                  | Actual Result | Pass/Fail | Additional Info                                   |
| ------------ | ---------------- | ---------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | ------------- | --------- | ------------------------------------------------- |
| CS-1         | Instantiation    | Verify that creating a `ComparisonSettings` object defaults weights properly | 1. Instantiate `ComparisonSettings` without parameters<br>2. Check default attribute values (salaryWeight=1, bonusWeight=1, etc.) | Default values are set as documented             | TBD           | TBD       |                                                   |
| CS-2         | Attribute update | Confirm that attributes can be updated correctly                             | 1. Instantiate `ComparisonSettings`<br>2. Set weight attributes to new values<br>3. Validate updated attributes                   | Updated values reflect correctly in the instance | TBD           | TBD       | Typically tested indirectly via `SettingsManager` |

### 2.9 Class: `JobRanker`

| Test Case ID | Method              | Purpose                                      | Steps                                                                                | Expected Result                                              | Actual Result | Pass/Fail | Additional Info |
| ------------ | ------------------- | -------------------------------------------- | ------------------------------------------------------------------------------------ | ------------------------------------------------------------ | ------------- | --------- | --------------- |
| JR-1         | `rankJobsByScore()` | Verify the ranking of jobs by computed score | 1. Create a list of jobs with various attributes<br>2. Call method<br>3. Check order | Jobs are sorted by descending or ascending score as intended | TBD           | TBD       |                 |

### 2.10 Class: `JobComparison`

| Test Case ID | Method                 | Purpose                                                              | Steps                                                         | Expected Result                                          | Actual Result | Pass/Fail | Additional Info |
| ------------ | ---------------------- | -------------------------------------------------------------------- | ------------------------------------------------------------- | -------------------------------------------------------- | ------------- | --------- | --------------- |
| JC-1         | `generateComparison()` | Validate the generated comparison details/text between multiple jobs | 1. Provide two or more jobs<br>2. Call `generateComparison()` | A structured comparison result that outlines differences | TBD           | TBD       |                 |

### 2.11 Class: `AppDatabase`

| Test Case ID | Method                 | Purpose                                                                       | Steps                                                                                        | Expected Result                          | Actual Result | Pass/Fail | Additional Info |
| ------------ | ---------------------- | ----------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------- | ---------------------------------------- | ------------- | --------- | --------------- |
| ADB-1        | `getInstance(context)` | Verify singleton instance retrieval of the database                           | 1. Call `getInstance(context)` multiple times<br>2. Compare the returned references          | The same instance is returned each time  | TBD           | TBD       |                 |
| ADB-2        | `jobDao()`             | Confirm that `jobDao` is accessible and returns the correct DAO instance      | 1. Call `AppDatabase.getInstance()`<br>2. Retrieve `jobDao()`<br>3. Validate returned object | A valid `JobDao` object is returned      | TBD           | TBD       |                 |
| ADB-3        | `settingsDao()`        | Confirm that `settingsDao` is accessible and returns the correct DAO instance | 1. Call `AppDatabase.getInstance()`<br>2. Retrieve `settingsDao()`<br>3. Validate object     | A valid `SettingsDao` object is returned | TBD           | TBD       |                 |

### 2.12 Class: `JobDao`

| Test Case ID | Method            | Purpose                                              | Steps                                                                                                    | Expected Result                    | Actual Result | Pass/Fail | Additional Info |
| ------------ | ----------------- | ---------------------------------------------------- | -------------------------------------------------------------------------------------------------------- | ---------------------------------- | ------------- | --------- | --------------- |
| JD-1         | `insert(Job)`     | Ensure a new `Job` is inserted into the database     | 1. Create a new `Job`<br>2. Call `insert(Job)`<br>3. Validate the job is persisted in the DB             | The job appears in the DB          | TBD           | TBD       |                 |
| JD-2         | `update(Job)`     | Verify an existing `Job` entry is updated            | 1. Retrieve a job<br>2. Modify it<br>3. Call `update(Job)`<br>4. Check DB for updated fields             | The job is updated with new values | TBD           | TBD       |                 |
| JD-3         | `delete(Job)`     | Confirm a `Job` can be removed from the database     | 1. Retrieve a job<br>2. Call `delete(Job)`<br>3. Check DB for removal                                    | The job is removed from DB         | TBD           | TBD       |                 |
| JD-4         | `getJobById(int)` | Validate retrieving a specific `Job` by its ID       | 1. Insert a new `Job`<br>2. Call `getJobById(newJobId)`<br>3. Compare returned job with inserted job     | The correct job object is returned | TBD           | TBD       |                 |
| JD-5         | `getAllJobs()`    | Check retrieving all `Job` objects from the database | 1. Ensure multiple jobs exist in DB<br>2. Call `getAllJobs()`<br>3. Compare list with actual DB contents | All existing jobs are returned     | TBD           | TBD       |                 |

### 2.13 Class: `SettingsDao`

| Test Case ID | Method             | Purpose                                           | Steps                                                                                                      | Expected Result                                          | Actual Result | Pass/Fail | Additional Info |
| ------------ | ------------------ | ------------------------------------------------- | ---------------------------------------------------------------------------------------------------------- | -------------------------------------------------------- | ------------- | --------- | --------------- |
| SD-1         | `insert(Settings)` | Ensure a new `Settings` object is stored          | 1. Create a `Settings` object<br>2. Call `insert(settings)`<br>3. Check DB for new settings entry          | The settings entry is inserted into the DB               | TBD           | TBD       |                 |
| SD-2         | `update(Settings)` | Verify that existing `Settings` record is updated | 1. Insert or fetch existing settings<br>2. Modify<br>3. Call `update(settings)`<br>4. Check DB for changes | The settings record is updated correctly in the database | TBD           | TBD       |                 |
| SD-3         | `getSettings()`    | Confirm retrieval of the current settings record  | 1. Ensure at least one settings record exists<br>2. Call `getSettings()`<br>3. Compare returned object     | The correct settings object is returned                  | TBD           | TBD       |                 |

---

**Note**:

- **Expected Result** indicates the outcome we anticipate if the feature is functioning correctly.
- **Actual Result** and **Pass/Fail** columns are to be filled in after test execution.
- Some tests (e.g., for `JobOffer` or `ComparisonSettings`) may be covered implicitly through other classes (like `JobDao`, `SettingsManager`) if they delegate all logic.

---

### Additional Test Cases for Higher-Level Testing

In order to cover functionality and UI interactions beyond unit tests, the following tables illustrate **Integration Tests**, **System Tests**, and **Manual/Exploratory Tests**.

---

### Integration Tests

| Test Case ID | Title                                  | Purpose                                                                                | Pre-Conditions                                                              | Steps                                                                                                                         | Expected Result                                                                                       | Actual Result | Pass/Fail | Additional Info |
| ------------ | -------------------------------------- | -------------------------------------------------------------------------------------- | --------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------- | ------------- | --------- | --------------- |
| IT-1         | Add a Job and Verify DB Integration    | Ensure `JobManager` and `AppDatabase` (through `JobDao`) work together as intended     | - `AppDatabase` is accessible<br>- No or few existing Job records in the DB | 1. Create a `Job` object in memory<br>2. Call `JobManager.addJob(job)`<br>3. Retrieve the job list via `JobManager.getJobs()` | The new `Job` is successfully persisted to the DB, and the retrieved list matches the inserted record | TBD           | TBD       |                 |
| IT-2         | Update Settings and Verify Persistence | Confirm that `SettingsManager` updates the DB correctly and retrieves the updated data | - `AppDatabase` is accessible<br>- Default or initial settings in the DB    | 1. Call `SettingsManager.setWeights()` with new weight values<br>2. Call `SettingsManager.getWeights()`<br>3. Compare results | New weights are written to the DB, and subsequent retrieval reflects the updated settings             | TBD           | TBD       |                 |

---

### System Tests

| Test Case ID | Scenario                              | Purpose                                                                              | Pre-Conditions                                                                          | Steps                                                                                                                                                        | Expected Result                                                                                                      | Actual Result | Pass/Fail | Additional Info                              |
| ------------ | ------------------------------------- | ------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------- | ------------- | --------- | -------------------------------------------- |
| ST-1         | Complete User Flow: Add and Compare   | Validate end-to-end flow from adding a new job to comparing jobs in the UI           | - Application is running<br>- Main Menu is visible<br>- DB is empty or has minimal data | 1. Launch the application<br>2. From Main Menu, select "Add Job"<br>3. Enter new job details<br>4. Return to Main Menu<br>5. Select "Compare Jobs"           | A new Job is created successfully, and the comparison screen displays the correct comparison result or relevant info | TBD           | TBD       | Ensures the user flow is smooth and correct  |
| ST-2         | Edit Existing Job and Confirm Changes | Ensure changes to an existing job are correctly reflected in the UI and the database | - Application is running<br>- At least one Job record exists in the DB                  | 1. From Main Menu, choose "Manage Jobs"<br>2. Edit one of the existing Job entries<br>3. Save changes<br>4. Check the updated entry in subsequent operations | The edited job data is correctly saved in the DB and displayed in the job list or comparison feature                 | TBD           | TBD       | Checks data refresh in UI and DB consistency |

---

### Manual UI/Exploratory Tests

| Test Case ID | Scenario/Feature     | Purpose                                                                                                           | Steps                                                                                                                                          | Expected Result                                                                                                   | Actual Result | Pass/Fail | Additional Info                               |
| ------------ | -------------------- | ----------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------- | ------------- | --------- | --------------------------------------------- |
| MT-1         | Main Menu Navigation | Verify that each main menu item is accessible and leads to the correct screen                                     | 1. Launch the application<br>2. Observe main menu options<br>3. Navigate to each option (Manage Jobs, Settings, Compare Jobs, etc.)            | Each menu item transitions to the intended screen without crashes or unexpected behavior                          | TBD           | TBD       | Ensures overall UI consistency and navigation |
| MT-2         | Invalid Inputs       | Assess how the application handles unusual or invalid input (e.g., negative salaries, blank job titles) in the UI | 1. Attempt to create or edit a job with invalid or empty fields<br>2. Observe whether error messages are displayed or data entry is restricted | The system should display validation messages or prevent invalid submissions without causing unhandled exceptions | TBD           | TBD       | Useful for finding data validation edge cases |

---

**Notes**:

- **Integration Tests** focus on verifying interactions among modules (e.g., `JobManager` ↔ `AppDatabase`, `SettingsManager` ↔ `AppDatabase`).
- **System Tests** cover full end-to-end scenarios from the user’s perspective, ensuring that all components work together seamlessly.
- **Manual UI/Exploratory Tests** target interface interactions and user experience validation, which often require human observation.
