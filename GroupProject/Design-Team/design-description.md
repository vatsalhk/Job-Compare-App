**UML Design Document & Design Description Document**

# **UML Class Diagram Design Description**

## **1. Entry Point & Main Menu**
### **Requirement:**
When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet).

### **Design Realization:**
- A `JobComparisonApp` class acts as the entry point and manages application flow.
- A `MainMenu` class provides access to all core functionalities.
- The `JobComparisonApp` interacts with `JobManager`, `SettingsManager`, and `ComparisonManager` to control logic for entering/editing job details, adjusting settings, and comparing jobs.

## **2. Current Job Details**
### **Requirement:**
User can enter or edit current job details, including:
- Title
- Company
- Location (city and state)
- Cost of living index
- Yearly salary
- Yearly bonus
- Tuition reimbursement
- Health insurance ($0-$1000 inclusive + 2% of AYS annually)
- Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary)
- Child Adoption Assistance (expressed as a lump sum $0 to $30000 inclusive available over 5 years)
- Save or cancel changes

### **Design Realization:**
- `Job` class encapsulates job details.
- `JobManager` handles job creation, storage, and updates.
- UI will interact with `JobManager` to modify the current job and persist the data.
- `Job` handles calculating total health insurance, which includes 2% of AYS.
- `Job` class includes boolean attribute `currentJob` to indicate current job status.

## **3. Job Offers**
### **Requirement:**
User can enter multiple job offers with the same attributes as the current job.
- Save or cancel entry.
- Compare a saved offer with the current job.

### **Design Realization:**
- `JobOffer` class extends `Job`.
- `JobManager` stores multiple job offers.
- UI interacts with `JobManager` for CRUD operations.
- `ComparisonManager` allows instant comparisons.
- `JobOffer` class inherits boolean attribute `currentJob` from `Job` to indicate job offer.

## **4. Comparison Settings**
### **Requirement:**
Users can assign integer weights (0-9) to each factor influencing job comparison.

### **Design Realization:**
- `ComparisonSettings` class manages weight values.
- `SettingsManager` handles persistence and retrieval of weights.
- UI interacts with `SettingsManager` to adjust and save settings.

## **5. Compare Job Offers**
### **Requirement:**
- Show a ranked list of jobs including the current job.
- Allow selection of two jobs for comparison.
- Display comparison details, including adjusted salaries and benefits.
- Compute job scores based on a weighted average formula:
  
  `JS = AYS + AYB + TR + HI + EPSD + (CAA/5)`
  
### **Design Realization:**
- `ComparisonManager` computes job scores and rankings.
- `JobRanker` sorts jobs based on `JS`.
- UI provides job selection and triggers comparison.
- `JobComparison` class generates comparison output.

## **6. User Interface (UI) Considerations**
### **Requirement:**
The UI must be intuitive and responsive.

### **Design Realization:**
- The UI is not directly represented in UML.
- GUI components will interact with `JobManager`, `SettingsManager`, and `ComparisonManager` to retrieve and update data.
- Responsiveness and layout concerns are handled in implementation.

## **7. Data Persistence and System Constraints**
### **Requirement:**
The system runs on a single device with no network communication.

### **Design Realization:**
- Persistence handled via local storage mechanisms within `JobManager` and `SettingsManager`.
- All job and comparison data will be persistently stored using a file-based system (e.g., JSON or a local database) to ensure data is retained across sessions.
- No distributed system concerns.

## **Additional Explanation & Assumptions**
- **Assumption:** The system operates in a single-user mode, meaning no concurrency handling is needed.
- **Assumption:** All job-related data is entered manually; no external data sources or APIs are integrated.
- **Application-Specific Behavior:** While the UI facilitates user interaction, the actual ranking and job comparison logic is implemented in `ComparisonManager`, ensuring separation of concerns.
- **File Storage:** While not explicitly mentioned in UML, data persistence is assumed to be handled via local JSON or a structured file storage mechanism to ensure data retention.
- **Validation Mechanisms:** Input validation (such as ensuring salary is a positive number) is assumed to be handled in the `JobManager` and `SettingsManager` classes.

## **Conclusion**
In this design doc, we aimed to build a system that is both easy to use and maintain. The JobComparisonApp serves as the central point, coordinating different managers to handle job data, settings, and comparisons effectively. The logic for ranking jobs and calculating scores is cleanly separated into ComparisonManager, ensuring that the UI remains simple and focused on user interaction. Data persistence ensures that users don't lose their job information, even if they close the application. Overall, this design provides a structured and scalable approach to job comparison while keeping the implementation straightforward.
