Requirement 1: When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet).  

Design 1: I designed a class called mainMenu, that allow user to achieve these requests by navigating to different interfaces with a function: -userSelection(). The options are: 1) edit or enter job details with class jobManager enterjob(). 2) joboffer class is used to enter job offers 3) adjust comparision settings with Class comparisionSetting , and 4)  class JobComparision to compare job offers. 
- Therefore mainMenu has a depdency on jobManager, comparisionSettings, and JobComparison 

Requirement 2:  a: When choosing to enter current job details, a user will:
Be shown a user interface to enter (if it is the first time) or edit all the details of their current job, which consists of: Title, Company, Location(entered as city and state), Cost of living in the location (expressed as an index), Yearly salary , Yearly bonus ,Tuition Reimbursement ($0 to $15000 inclusive annually), Health Insurance ($0-$1000 inclusive + 2% of AYS annually) Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary) , Child Adoption Assistance (expressed as a lump sum $0 to $30000 inclusive available over 5 years)
b: Be able to either save the job details or cancel and exit without saving, returning in both cases to the main menu.

Design 2: 
- I create a jobManager class that can manage the current job offer attributes, and alow users to enter, edit or save job details with operation: enterjob(), savejob() and canceljob(). 
- And all the job attributes are saved in jobDetails class with attributes: title, company, city, state, cost of living, yearly salary, yearly bonus, tuition reimbursement, health insurance, employee product/service discount and child adoption assistance. JobManager associates with JobDetail. 
- JobManager has an aggregation relationship with jobDetails because it manage and stores multiple jobDetail instances.



Requirement 3: When choosing to enter job offers, a user will:
- Be shown a user interface to enter all the details of the offer, which are the same ones listed above for the current job.
- Be able to either save the job offer details or cancel.
- Be able to (1) enter another offer, (2) return to the main menu, or (3) compare the offer (if they saved it) with the current job details (if present).

Design 3: 
- jobManager class can iherits the jobDetails class. enterJob() in jobManager class allow users to enter job offer information. 
- save () and cancel () can help user to save input information or canceel their edit and retrun to main menu. 
- getjob() will retrive information of other offer. jobcomparisionClass help to compare different job offers. 
- - JobManager has an aggregation relationship with jobDetails because it manage and stores multiple jobDetail instances. Mainmenu has a dependency on JobManager. 


Requirement 4: 
- When adjusting the comparison settings, the user can assign integer weights to: Yearly salary, Yearly bonus, Tuition Reimbursement, Health Insurance, Employee Product/Service Discount, Child Adoption Assistance
- NOTE: These factors should be integer-based from 0 (no interest/don’t care) to 9 (highest interest). Default value for all weights: 1 If no weights are assigned, all factors are considered equal.
- The user must be able to either save the comparison settings or cancel both will return the user to the main menu.

Design 4: 
- The comparisonSetting class stores the weight of all the attributes of offer. 
- All the attributes have a default value of 1. 
- saveWeight() allows users to save the comparison settings. resetWeights() restores the default setting, and return to main menu. 
- Mainmenu has a dependency on comparisonSetting class. 


Requirement 5: 
When choosing to compare job offers, a user will: 
- Be shown a list of job offers, displayed as Title and Company, ranked from best to worst (see below for details), and including the current job (if present), clearly indicated.
- Select two jobs to compare and trigger the comparison.
Be shown a table comparing the two jobs, displaying, for each job:
Title, Company, Location , Yearly salary adjusted for cost of living, Yearly bonus adjusted for cost of living, Tuition Reimbursement (TR)
Health Insurance (HI) , Employee Product/Service Discount (EPSD)
Child Adoption Assistance (CAA), Job Score - (JS) Calculation shown in Requirement #6
- Be offered to perform another comparison or go back to the main menu.

Design 5: 
- A class called jobComparison include function called rankJob (jobDetail, comparisonSetting), calculateJobscore(list<jobDetail>, comparisonSetting) and compareJobs(jobDetail job1, jobDetail job2)
- rankJob(list<jobDetail>, comparisonSetting) can view the list of job offers. 
- calJobscore(list<jobDetail>, comparisonSetting), calculate the job score based on weights in comparisonSettings. 
- compareJobs(jobDetail job1, jobDetail job2) compare the job scores of different jobs. 
- jobComparison has associate with jobManager and ComparisonSetting because it retrieve weights from comparisonSetting for weight calculation and job ranking, and retreives job details from jobManager to perform job comparison. 

Requirement 6: 
When ranking jobs, a job’s score is computed as the weighted average of:

JS = AYS + AYB + TR + HI + EPSD + (CAA/5)
where:
AYS = Yearly Salary Adjusted for cost of living
AYB = Yearly Bonus Adjusted for cost of living
TR = Tuition Reimbursement ($0 to $15000 inclusive annually)
HI = Health Insurance ($0-$1000 inclusive + 2% of AYS annually)
EPSD = Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary)
CAA = Child Adoption Assistance (expressed as a lump sum available over 5 years)

Design 6: 
- The function calJobscore(list<jobDetail>, comparisonSetting) in jobComparison class is for calculate the weighted job offer score


Requirement 7: The user interface must be intuitive and responsive.

Design 7: will work on this in later assignment, this is not covered in UML. 

Requirement 8: 
For simplicity, you may assume there is a single system running the app (no communication or saving between devices is necessary).

Design 8: Not included here, also can no be covered in UML 