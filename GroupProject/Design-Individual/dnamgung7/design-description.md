# Design Description

<b>**1.** When the app is started, the user is presented with the main menu, which allows the user to (1) enter or edit current job details, (2) enter job offers, (3) adjust the comparison settings, or (4) compare job offers (disabled if no job offers were entered yet<sup>1</sup>).\
<sup>1</sup>To be precise, this functionality will be enabled if there are either (1) at least two job offers, in case there is no current job, or (2) at least one job offer, in case there is a current job.</b>

<span style="color: green;">DHN: To realize this requirement, I added the entry point class, JobOfferComparisonApp, which allows the user to (1) enter or edit current job details through the setCurrentJob(CurrentJob) method, (2) enter job offers through the enterJobOffer(JobOffer) method, (3) adjust the comparison settings through the adjustComparisonSetting(ComparisonSetting) method, or (4) compare job offers through the runCompareJobOffer() method. For #4, the system will keep track whether CurrentJob is set, using the Boolean attribute currentJobSet, and keep a running total of JobOffer, using the public attribute jobOfferCount. Through these two attributes, the system will be able to disable compare job offers if it doesn't meet either of the two conditions stated in the footnote.</span>

<b>**2.** When choosing to enter current job details, a user will:\
**a.** Be shown a user interface to enter (if it is the first time) or edit all the details of their current job, which consists of:\
**i.** Title\
**ii.** Company\
**iii.** Location (entered as city and state)\
**iv.** Cost of living in the location (expressed as an index)\
**v.** Yearly salary\
**vi.** Yearly bonus\
**vii.** Tuition Reimbursement ($0 to $15000 inclusive annually)\
**viii.** Health Insurance ($0-$1000 inclusive + 2% of AYS annually)\
**ix.** Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary)\
**x.** Child Adoption Assistance (expressed as a lump sum $0 to $30000 inclusive available over 5 years)\
**b.** Be able to either save the job details or cancel and exit without saving, returning in both cases to the main menu.
</b>

<span style="color: green;">DHN: To realize this requirement, I added the setCurrentJob(CurrentJob) method within the entry point class, JobOfferComparisonApp, such that it will allow the user to set all the current job attributes in the CurrentJob class. Title will be captured in the String attribute title, Company will be captured in the String attribute company, Location will be captured in the String attribute location, Cost of Living in the Location will be captured in the Integer attribute costOfLiving, Yearly Salary will be captured in the Float attribute yearlySalary, Yearly Bonus will be captured in the Float attribute yearlyBonus, Tuition Reimbursement will be captured in the Float attribute tuitionReimbursement, Health Insurance will be captured in the Float attribute healthInsurance, Employee Product/Service Discount will be captured in the Float attribute employeeDiscount, and Child Adoption Assistance will be captured in the Float attribute childAdoptionAssistance.\
\
Although not expressly stated in the diagram, there will be validation rules to ensure: tuitionReimbursement does not exceed $15000, healthInsurance does not exceed $1000 (we can assume that the additional 2% of AYS is calculated in the Job Score and therefore does not need to be included here), employeeDiscount does not exceed 18% of yearlySalary, and childAdoptionAssistance does not exceed $30000.\
\
Finally, user will be able to save, cancel and exit without saving, returning in both cases to the main menu through the corresponding methods in CurrentJob: save(), cancel(), main_menu().</span>

<b>**3.** When choosing to enter job offers, a user will:\
**a.** Be shown a user interface to enter all the details of the offer, which are the same ones listed above for the current job.\
**b.** Be able to either save the job offer details or cancel.\
**c.** Be able to (1) enter another offer, (2) return to the main menu, or (3) compare the offer (if they saved it) with the current job details (if present).
</b>

<span style="color: green;">DHN: To realize this requirement, I added the enterJobOffer(JobOffer) method within the entry point class, JobOfferComparisonApp, such that it will allow the user to set all the job offer attributes in the JobOffer class. The attribute names and data types are identical to the names and data types found in CurrentJob. The user will be able to save the job offer details or cancel through the methods save() and cancel(), respectively. Moreover, the user will be able to add another job offer upon saving the initial job offer through the restart() method, which will clear the form and allow the user to enter the info for the next job offer. The user can go to the main menu with the main_menu() method. Finally, the user can compare the job offer with the current job using the compareJobOffer(JobOffer, CurrentJob) method. Although not expressly stated in the diagram, this option can be activated if the job offer is saved and the attribute currentJobSet is set as true. </span>

<b>**4.** When adjusting the comparison settings, the user can assign integer weights to:\
**a.** Yearly salary\
**b.** Yearly bonus\
**c.** Tuition Reimbursement\
**d.** Health Insurance\
**e.** Employee Product/Service Discount\
**f.** Child Adoption Assistance\
NOTE: These factors should be integer-based from 0 (no interest/don’t care) to 9 (highest interest). Default value for all weights: 1\
**-** If no weights are assigned, all factors are considered equal.\
**-** The user must be able to either save the comparison settings or cancel both will return the user to the main menu.
</b>

<span style="color: green;">DHN: To realize this requirement, I added the adjustComparisonSetting(ComparisonSetting) method within the entry point class, JobOfferComparisonApp, such that it will allow the user to set all the comparison weight attributes in the ComparisonSetting class. The weight for Yearly Salary will be captured in the Integer attribute yearlySalary, the weight for Yearly Bonus will be captured in the Integer attribute yearlyBonus, the weight for Tuition Reimbursement will be captured in the Integer attribute tuitionReimbursement, the weight for Health Insurance will be captured in the Integer attribute healthInsurance, the weight for Employee Product/Service Discount will be captured in the Integer attribute employeeDiscount, and the weight for Child Adoption Assistance will be captured in the Integer attribute childAdoptionAssistance. As shown in ComparisonSetting, all default weights are set to 1. Although not expressly stated in the diagram, there will be validation rules to ensure that the weights are between 0 to 9 inclusive. Finally, user will be able to save, cancel and exit without saving, returning in both cases to the main menu through the corresponding methods in ComparisonSetting: save(), cancel(), main_menu().</span>

<b>**5.** When choosing to compare job offers, a user will:\
**a.** Be shown a list of job offers, displayed as Title and Company, ranked from best to worst (see below for details), and including the current job (if present), clearly
indicated.\
**b.** Select two jobs to compare and trigger the comparison.\
**c.** Be shown a table comparing the two jobs, displaying, for each job:\
**i.** Title\
**ii.** Company\
**iii.** Location\
**iv.** Yearly salary adjusted for cost of living\
**v.** Yearly bonus adjusted for cost of living\
**vi.** Tuition Reimbursement (TR)\
**vii.** Health Insurance (HI)\
**viii.** Employee Product/Service Discount (EPSD)\
**ix.** Child Adoption Assistance (CAA)\
**x.** Job Score - (JS) Calculation shown in Requirement #6\
**d.** Be offered to perform another comparison or go back to the main menu.
<b>

<span style="color: green;">DHN: To realize this requirement, I added the CompareJobOffer class, which captures the List of JobOffer in the attribute jobOffers and captures the CurrentJob in the attribute currentJob. Although not expressly stated in the diagram, the system will display both in a table format with their corresponding Title and Company values and sort the results in order from best to worst based on the Job Score. The user will be able to select two results and run the compareOffer(...) method, which will return the CompareResult object to display the comparison results. The CompareResult object will display the set of 10 attributes above for 2 job offers or 1 job offer and current job, based on the user's selection. Lastly, the user will be able to perform another comparison by resetting the results and selections through the restart() method. Alternatively, the user may return to the main menu through the main_menu() method.</span>

<b>**6.** When ranking jobs, a job’s score is computed as the weighted average of:\
JS = AYS + AYB + TR + HI + EPSD + (CAA/5)\
where:\
AYS = Yearly Salary Adjusted for cost of living\
AYB = Yearly Bonus Adjusted for cost of living\
TR = Tuition Reimbursement ($0 to $15000 inclusive annually)\
HI = Health Insurance ($0-$1000 inclusive + 2% of AYS annually)\
EPSD = Employee Product/Service Discount (dollar amount up to 18% of Yearly Salary)\
CAA = Child Adoption Assistance (expressed as a lump sum available over 5 years
</b>

<span style="color: green;">DHN: To realize this requirement, I added derived properties, jobScore1 and jobScore2, to class CompareResult, wherein jobScore1 will calculate the JS value of job offer 1 and jobScore2 will calculate the JS value of either job offer 2 or the current job.</span>

<b>**7.** The user interface must be intuitive and responsive.</b>

<span style="color: green;">DHN: This is not represented in my diagram, as it will be handled within the GUI implementation.</span>

<b>**8.** For simplicity, you may assume there is a single system running the app (no communication or saving between devices is necessary).</b>

<span style="color: green;">DHN: To realize this, I added a single system running the app through the entry point class, JobOfferComparisonApp.</span>