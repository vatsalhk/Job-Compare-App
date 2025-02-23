# **Use Case Model**

## **Author**: Team080

##  1. Use Case Diagram

![alt text](./images/use_case_diagram.png 'JobCompare App Use Case')

---

## 2. Use Case Descriptions

In this case, the user can interact with the system called JobCompare APP in four general uses: Adjust Comparison Settings, Enter Job Offers, Compare Job Offers, Update Current Job. Other use cases will connect with the four general use.

### **2.1 Adjust Comparison Settings**

Requirements:

- Allow user to update the weights of the variables related to offer scores.

Pre-conditions:

- User selects Adjust Comparison Settings on the main page.

Post-conditions:

- Save or cancel saving and return to the Main Menu.

Scenarios:

- Normal Flow:
   -  User selects "Adjust Comparison Settings" on the Main Menu.
   -  User assigns weights to variables.
   -  User selects "Save Settings" to save the settings and return to Main Menu.
- Alternate Flow:
    - User selects "Cancel" to discard the changes and return to Main Menu.

### **2.2 Enter Current Job Details**

Requirements:

- Allow user to add or update details for the current job.

Pre-conditions:

- User navigates to "Enter Current Job Details" from the Main Menu.  

Post-conditions:

- The current job details are updated if user chooses to save it or no change if user selects cancel. Both actions will lead the user back to Main Menu.

Scenarios:

- Normal flow:
  - User selects "Enter Current Job Details".
  - User adds or edits job data.
  - User selects "Save Job Details", which then returns the user to Main Menu.
- Alternate flow:
  - User selects "Cancel" to discard the changes and return to Main Menu.

### **2.3 Enter Job Offers**

Requirements:

- Allow users to enter a job offer for comparison and then return to the Main Menu.

Pre-conditions:

- User selects "Enter Job Offers" on the Main Menu

Post-conditions:

- Job offer will be saved if user chooses to, or return to Main Menu, or compare the offer with current job, if any.

Scenarios:

- Normal flow:
  - User selects "Enter Job Offers" on the Main Menu.
  - User adds job offer details.
  - User selects "Save Job Offer" to save the data.
- Alternate flow:
  - User selects "Cancel" and no data will be saved, which then returns user to Main Menu.
- Exceptional flow:
  - User selects "Enter Another Offer" to generate a blank form for new data entry.
  - User selects "Compare with Current Job" to compare saved job offer to current job (if any), displaying the results on "Job Comparison Results" page.

### **2.4 Compare Job Offers**

Requirements:

- Allow the user to compare two job offers, including the current job if available.

Pre-conditions:

- Either (1) at least one job offer and current job have been saved in the database or
- (2) at least two job offers have been saved in the database.
- User selects "Compare Job Offers" on the Main Menu.

Post-conditions:

- The comparison list is displayed is descending order based on job rank score.
- And the user can return to the Main Menu or start another comparison.

Scenarios:

- Normal flow:
  - User selects "Compare Job Offers".
  - System displays a list of offers (List Ranked Offers).
  - User selects two offers, then system returns the job details and calculated job scores.
  - Comparison table is shown in "Job Comparison Results".
- Alternate flows:
  - User returns to "Main Menu".
  - User performs another comparison.

### **2.5 List Ranked Offers**

Requirements:

- Display a list of job offers and rank from best to worst. Include current job if applicable.

Pre-conditions:

- Either (1) at least one job offer and current job have been saved in the database or 
- (2) at least two job offers have been saved in the database.

Post-conditions:

- Display the rank list and user can select offer to compare.

Scenarios:

- Normal flow:
  - System displays ranked job offers based on the calculated score.
- Alternate flow:
  - User return to Main Menu.

### **2.6 Calculate Score**

Requirements:

- Calculate the score of each job offer with the weighted equation provided.

Pre-conditions:

- Job offer details exist in the database, and user selects to compare jobs.

Post-conditions:

- The job offers are ranked based on the calculated scores.

Scenarios:

- Normal Flow:
  - System calculates the scores of each job offer.
- Alternate flow:
  - If the information is not complete, skip the calculation.

### **2.7 Compare Selected Jobs**

Requirements:

- Display a comparison of two selected job offers.

Pre-conditions:

- User selects two job offers (or one job offer and current job) from the rank list.

Post-conditions:

- The comparison table is displayed.

Scenarios:

- Normal Flow:
  - User selects two job offers (or one job offer and current job).
  - The comparison table is displayed.
- Alternate Flow:
  - User returns to the ranked list from comparison table.
  - User returns the Main Menu.

### **2.8 Return to Main Menu**

Requirements:

- User returns to the Main Menu from most of the pages.

Pre-conditions:

- User chooses to save or cancel any edits, discard changes, or complete actions.

Post-conditions:

- Main Menu is displayed.

Scenarios:

- Normal flow:
  - System redirects user automatically after saving or cancelling actions.
- Alternate flow:
  - User selects "Main Menu" from the UI screen.