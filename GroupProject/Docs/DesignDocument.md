# **Design Document**

**Author**: Team080

## **1. Design Considerations**

### **1.1 Assumptions**

- The application is designed for **a single user**, with no need for authentication or multi-user management and no concurrency handling is needed.
- **All data will be stored locally using SQLite**, ensuring persistence across sessions.
- **Data persistence is limited to SQLite and SharedPreferences**; if the app is uninstalled, all data will be lost.
- All job-related data is entered manually; no external data sources or APIs are integrated.For example,The **cost of living index** must be manually entered.
- **Comparison weights** range from **0 to 9**, with a default value of 1.
- The app is developed for **Android 14 (API Level 34)** with Android 14’s SDK and features.to ensure compatibility with modern devices.
- The application is designed to handle a **limited number of job offers**, so performance optimizations for large datasets are not a priority.
- The app **does not require an internet connection** to function; all operations will work in offline mode.
- **The UI must be responsive and adaptable to different screen sizes** (phones & tablets).

### **1.2 Constraints**

- The project **must be developed in Java**, using **Android Studio** as the IDE.
- The system **must function without an internet connection**, ensuring an offline-first approach.
- The **database must be stored locally (SQLite)** and cannot rely on external servers.
- **Data will not be encrypted** as the application is designed for local job comparison only and does not handle sensitive or confidential information.
- The **UI must be user-friendly and support intuitive job comparison**.

### **1.3 System Environment**

- **Hardware**: Android devices running API Level 34 or higher.
- **Software**:
  - Android Studio (IDE)
  - SQLite (local database, using Room Persistence Library for simplified data management)
  - XML(UI Design)
  - JUnit for unit testing
  - Espresso for UI testing
  - **Gradle (Build and Dependency Management)**
- **Security Considerations**: Data is stored in SQLite without encryption, as the application does not handle sensitive or confidential user information.

---

## **2. Architectural Design**

### **2.1 Component Diagram**

The application follows an **MVC (Model-View-Controller) architecture** to separate concerns and improve maintainability.

#### **Component Overview**

| **Component**                  | **Description**                                                      |
| ------------------------------ | -------------------------------------------------------------------- |
| **UI Layer (View)**            | Handles user interactions and displays job comparison results.       |
| **Service Layer (Controller)** | Contains business logic, including job ranking and weighted scoring. |
| **Database Layer (Model)**     | Stores job details, offers, and user settings using SQLite.          |

#### **Component Diagram**

![Component Diagram](./images/component_diagram.png)

- **UI Layer (View)**: Handles user input and displays data.
- **Service Layer (Controller)**: Processes business logic and handles job comparisons.
- **Database Layer (Model)**: Uses SQLite with Room persistence to store job-related data.

### **2.2 Deployment Diagram**

Since this is a **single-user mobile application**, all components are deployed **locally** on an Android device with no external dependencies.

#### **Deployment Diagram**

![Deployment Diagram](./images/deployment_diagram.png)

- **Android Device**: Hosts the entire application.
- **JobCompareApp**: Runs the UI, service logic, and interacts with the SQLite database.
- **SQLite Database**: Stores all job-related data persistently.

---

## **3. Low-Level Design**

### **3.1 Class Diagram**

The system consists of multiple classes representing different functionalities.

#### Main Classes & Responsibilities

| **Class**                | **Responsibility**                                                                                                            |
|--------------------------|-------------------------------------------------------------------------------------------------------------------------------|
| `JobCompareApp`          | Custom `Application` subclass, serving as the entry point for the app. Typically used for global initialization (e.g., database, managers). |

---

#### UI Inferface Layer

| **Class**                | **Responsibility**                                                                                                            |
|--------------------------|-------------------------------------------------------------------------------------------------------------------------------|
| `MainActivity`           | Main screen of the application, displaying the primary menu or navigation options for editing, comparing, or adjusting settings.            |
| `AdjustSettingsActivity` | Allows users to modify and save `ComparisonSettings` (e.g., weights for salary, bonus, and other job factors).                              |
| `CompareJobsActivity`    | Enables users to select multiple jobs from the database to compare, or to view existing comparison data.                                   |
| `CompareResultActivity`  | Shows the comparison results for selected jobs, including detailed rankings or side-by-side contrasts.                                      |
| `EditCurrentJobActivity` | UI for editing the “current job,” letting users update salary, location, allowances, etc.                                                  |
| `EnterJobOfferActivity`  | UI for entering a new job or job offer, capturing details like job title, salary, benefits, and so forth.                                   |
| `JobAdapter`             | Used in a list or `RecyclerView` to map `Job`/`JobOffer` models to UI list items.                                                           |

---

#### Controller Layer

| **Class**                | **Responsibility**                                                                                                          |
|--------------------------|-----------------------------------------------------------------------------------------------------------------------------|
| `ComparisonManager`      | Orchestrates higher-level comparison logic against the database, potentially delegating to `JobRanker` for scoring and sorting. Provides APIs to the UI. |
| `JobManager`             | Encapsulates CRUD operations on `Job` and `JobOffer`, relying on `JobDao` under the hood.                                    |
| `SettingsManager`        | Manages reading and writing of `ComparisonSettings`, relying on `SettingsDao`.                                               |

---

#### DAO Layer

| **Class**     | **Responsibility**                                                                                                     |
|---------------|------------------------------------------------------------------------------------------------------------------------|
| `AppDatabase` | The Room-defined abstract database class, holding references to `JobDao`, `SettingsDao`, etc., and configuring the DB. |
| `JobDao`      | Defines CRUD operations for `Job` and `JobOffer` tables. Under the covers, it uses SQLite via Room.                    |
| `SettingsDao` | Defines CRUD operations for `ComparisonSettings` in the database.                                                      |

---

#### Model Layer

| **Class**            | **Responsibility**                                                                                 |
|----------------------|----------------------------------------------------------------------------------------------------|
| `ComparisonSettings` | Stores user-defined weighting factors for comparing different job attributes (salary, bonus, etc.).|
| `Job`                | Represents a base job entity with standard fields like salary, location, and title. Persistable via Room. |
| `JobOffer`           | A subclass or variation of `Job` with additional “offer-specific” fields, also stored in Room.     |

---

#### Service Layer

| **Class**       | **Responsibility**                                                                        |
|-----------------|-------------------------------------------------------------------------------------------|
| `JobComparison` | Encapsulates logic for comparing two jobs and determining outcome details (differences, winner/loser). |
| `JobRanker`     | Ranks multiple jobs by assigning scores based on `ComparisonSettings` weights, resulting in job ordering or best pick. |

---

#### **Class Diagram**

![Class Diagram](./images/design_3rd.png)

### **3.2 Other Diagrams**

#### **Sequence Diagram**

The **Sequence Diagram** illustrates how the system retrieves job details when a user selects "View Job Details." The process starts from the **MainMenu**, which calls **JobManager** to fetch job information. **JobManager** then interacts with **AppDatabase** to access **JobDao**, which executes the query and returns the job data. Finally, the job details are displayed to the user.

![Sequence Diagram](./images/sequence_diagram.png)

---

#### **State Diagram**

The **State Diagram** represents the different states of a job in the system. A job starts in the **Input** state when the user enters job details. It transitions to **Saved** once stored in the database. The job can then be **Modified**, **Compared** with other jobs, or **Deleted**. Modifications lead back to the **Saved** state, maintaining an editable workflow.

![State Diagram](./images/state_diagram.png)

---

#### **Activity Diagram**

The **Activity Diagram** outlines the process of job comparison. The user enters job details, which are then saved to the database. The system automatically ranks jobs based on weighted scores. If the user selects job comparison, the system fetches and compares the selected jobs, presenting the results to the user.

![Activity Diagram](./images/activity_diagram.png)

---

## **4. User Interface Design**

### **4.1 Main Menu**

This is the first screen that the user will see when they launch the app. This is the Main Menu, which includes 4 options:

- Edit Current Job Details
- Enter Job Offers
- Adjust Comparison Settings
- Compare Job Offers

![Main Menu GUI](./images/gui_main_menu.png)

### **4.2 Edit Current Job Details**

After pressing **Edit Current Job Details** from the Main Menu, the user will be presented with this screen.

![Job GUI](./images/gui_job.png)

### **4.3 Enter Job Offers**

After pressing **Enter Job Offers** from the Main Menu, the user will be presented with this screen.

![Job Offer GUI](./images/gui_job_offer.png)

### **4.4 Adjust Comparison Settings**

After pressing **Adjust Comparison Settings** from the Main Menu, the user will be presented with this screen.

![Settings GUI](./images/gui_settings.png)

### **4.5 Compare Job Offers**

After pressing **Compare Job Offers** from the Main Menu, the user will be presented with this screen.

![Compare GUI](./images/gui_compare.png)

### **4.6 Job Comparison Results**

The user can get to the **Job Comparison Results** screen in 2 ways:

- By pressing **Compare** within the **Compare Job Offers** screen, or
- By pressing **Compare w/ Current Job** within the **Enter Job Offer Details** screen.

![Compare Results GUI](./images/gui_compare_results.png)

