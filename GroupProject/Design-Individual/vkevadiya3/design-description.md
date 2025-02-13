# Requirements

1. When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet).  

-> To incorporate this requirement, I went with a design option and added a MainMenu class, which contains four methods for each one of the user actions listed above (e.g., enterOrEditCurrentJobDetails(), enterJobOfferings(), adjustComparisonSettings() and compareJobOffers()). This is also considered a starting point of the single-user application.


2. When choosing to enter current job details, a user will:
Be shown a user interface to enter (if it is the first time) or edit all the details of their current job, which consists of:
Title
Company
Location (entered as city and state)
Cost of living in the location (expressed as an index)
Yearly salary 
Yearly bonus 
Tuition Reimbursement ($0 to $15000 inclusive annually)
Health Insurance ($0-$1000 inclusive + 2% of AYS annually)
Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary) 
Child Adoption Assistance (expressed as a lump sum $0 to $30000 inclusive available over 5 years)
Be able to either save the job details or cancel and exit without saving, returning in both cases to the main menu.

-> To fulfill this requirement, I added the CurrentJob class, which has been derived from the Job class, to keep it separate from job offerings. I have added all properties listed above as class attributes for the general Job class, and CurrentJob will inherit all properties. It has a one-to-one relationship with MainMenu and will be triggered via enterOrEditCurrentJobDetails() function call. I have added two other classes to support the location type (is associated with Job via basedIn relation), which has state and city as attributes, and also generalized all attributes typed Money (assuming all figures will be in USD). I introduced two new derived attributes to store Yearly salary adjusted for cost of living (ays) and Yearly bonus adjusted for cost of living (ayb) which are calculated through class methods calculateAYS() and calculateAYB() respectively. Save or cancel options are part of GUI implementation, and range restriction will be handled in application logic.


3. When choosing to enter job offers, a user will:
Be shown a user interface to enter all the details of the offer, which are the same ones listed above for the current job.
Be able to either save the job offer details or cancel.
Be able to (1) enter another offer, (2) return to the main menu, or (3) compare the offer (if they saved it) with the current job details (if present).

-> I have added the JobOffering class, which is again derived from the general Job class and inherits all attributes. This is invoked by the enterJobOfferings() method. Entering another offer is a database CRUD operation and returning to the main menu is a UI interaction, which I haven't taken into consideration in the design. The only change with respect to the CurrentJob class is that a saved job offer can be compared with the CurrentJob, which is implemented through compareJobOffer() method. Again, enter another offer, return to the main menu and validation of current job details presence is not part of the UML design.


4. When adjusting the comparison settings, the user can assign integer weights to:
Yearly salary
Yearly bonus
Tuition Reimbursement
Health Insurance
Employee Product/Service Discount
Child Adoption Assistance
NOTE: These factors should be integer-based from 0 (no interest/don’t care) to 9 (highest interest). Default value for all weights: 1
If no weights are assigned, all factors are considered equal.
The user must be able to either save the comparison settings or cancel both will return the user to the main menu.

-> I have added ComparisonSettings which has all the above properties as class attributes initialized by the default value 1. This is invoked by the adjustComparisonSettings() method. Save and cancel options are database CRUD operation and GUI implementation respectively. Value restriction will also be handled at a later stage.


5. When choosing to compare job offers, a user will:
Be shown a list of job offers, displayed as Title and Company, ranked from best to worst (see below for details), and including the current job (if present), clearly indicated.
Select two jobs to compare and trigger the comparison.
Be shown a table comparing the two jobs, displaying, for each job:
Title
Company
Location 
Yearly salary adjusted for cost of living
Yearly bonus adjusted for cost of living
Tuition Reimbursement (TR)
Health Insurance (HI)  
Employee Product/Service Discount (EPSD)
Child Adoption Assistance (CAA)
Job Score - (JS) Calculation shown in Requirement #6
Be offered to perform another comparison or go back to the main menu.

-> This comparison will be invoked by the user from the main menu by selecting two jobs (current or offering) or from individual job offerings with a comparison to the current job. Both of these operations are associated with the Job class (or sub-class JobOffer and CurrentJob) and implemented by the association class "CompareJobOffers", which holds the jobScore attribute. Reason to consider jobScore as an association class attritube as compared to Job class attribute because it is calculated by the Job and ComparisonSettings class attributes oppose to ays and ayb. The only difference for general compare job offers is that calculations for job score is required for all jobs to list them as per rank, but it does impact the association class design and more of a system design. All others are UI design elements.


6. When ranking jobs, a job’s score is computed as the weighted average of:


JS = AYS + AYB + TR + HI + EPSD + (CAA/5)
where:
AYS = Yearly Salary Adjusted for cost of living
AYB = Yearly Bonus Adjusted for cost of living
TR = Tuition Reimbursement ($0 to $15000 inclusive annually)
HI = Health Insurance ($0-$1000 inclusive + 2% of AYS annually)
EPSD = Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary)
CAA = Child Adoption Assistance (expressed as a lump sum available over 5 years)



For example, if the weights are 2 for the yearly salary, 2 for the yearly bonus, 2 for Tuition Reimbursement, and 1 for all other factors, the score would be computed as:


JS = 2/9 * AYS + 2/9 * AYB + 2/9 * TR + 1/9 * HI + 1/9 * EPSD + 1/9 * (CAA/5) 

-> I have added the "calculateJobScore()" method in the CompareJobOffers association class to handle this calculation.


7. The user interface must be intuitive and responsive.

-> This is not considered at this level of design and will be considered while GUI implementation.


8. For simplicity, you may assume there is a single system running the app (no communication or saving between devices is necessary).

-> This requirement is not directly related to UML design, is a part of system interface design and will be tackled at a later stage.
