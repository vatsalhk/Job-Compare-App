# **Design Discussion**

## **OVERVIEW**
This document captures each team member's design for the *Job Offer Comparison App*, along with the pros and cons of each one. Additionally, it presents the team's final design and highlights the commonalities and differences between this design and the individual ones, justifying the main design decisions. Finally, the document wraps up with lessons learned throughout the design discussion process.

## **INDIVIDUAL DESIGNS**
### **Design 1**
![Design 1](./images/design1.png)

**Pros**
- Diagram is clear and easy to follow with detailed methods listed under class models.
- Good use of aggregation between `jobDetails` and `jobManager`, leveraging `is_currentjob` to differentiate between current job and job offers.
- Including calculation methods in `jobDetails` adds to the model's functionality.

**Cons**
- It should be designed as a backend project using Spring or a lightweight framework. Your model looks good, but you have mixed the services together. Remember, every service needs a controller to call a specific API, but this logical order is not clearly shown in the UML.
- Diagram could be improved by including multiplicity constraints.
- Capitalize class names.

### **Design 2**
![Design 2](./images/design2.png)

**Pros**
- The class classification is very detailed, which may add some clarity, but it is not necessary.
- Good use of cardinality in relationships; however, it is recommended to use standard notation (i.e., use `*` instead of a real star, such as `1..*`).

**Cons**
- The structure could be organized better to improve the readability of the workflow.
- `CurrentJob` appears to be redundant and can be included as a boolean attribute in `JobOffering`. Alternatively, there should be a relationship between `CurrentJob` and `JobOffering` due to the `compareJobOffer()` method.
- Avoid having an orphan class like `Money`. It could be added to `Job` as a float attribute instead. `Location` can also be added to `Job` as an attribute.

### **Design 3**
![Design 3](./images/design3.png)

**Pros**
- Better structured UML with framework.
- Diagram is clear and easy to follow.
- Good use of cardinality in relationships.

**Cons**
- Separate the attributes and operations in each class.
- In `ComparisonSettings`, all attributes should have a default value of `1`.
- It would be helpful to include a calculation operation for Health Insurance in `Job` class.
- To keep track of the status of the current job, it can be added to `Job` as a boolean attribute.

### **Design 4**
![Design 4](./images/design4.png)

**Pros**
- Design includes detailed information about the attributes and operations.

**Cons**
- The structure could be organized better to improve the readability of the workflow. Consider using a binary tree format in the future and ensure that circular dependencies are avoided.
- Lack of service function listed to show the calling logic.
- Consider making `CurrentJob` a boolean attribute in `JobOffer` to remove redundancy.
- Create a new class to store job details instead of having two classes, `CurrentJob` and `CompareResult`.

## **TEAM DESIGN**
![Team Design](./images/design.png)

**Commonalities between Team Design and Individual Designs**
- The Team Design is mainly based on Design 3, with additional details incorporated from Design 1.
- Namely, the `Job` class from Design 3 is updated to include the `calculateHealthInsurance()` operation from the `jobDetails` class in Design 1. 
- Additionally, the `Job` class from Design 3 is updated to include a boolean attribute `currentJob`, similar to `jobDetails` from Design 1.

**Differences between Team Design and Individual Designs**
- The Team Design, based on Design 3, offers a more structured framework by separating each service and incorporating dedicated controllers for each service. This approach enhances the reusability, maintainability, and scalability of the system.
- In Design 1, some services are combined, and the design lacks dedicated controllers for each individual service.
- Designs 2 and 4 lack the clear separation of controllers and services, resembling more of a GUI-based structure rather than a controller/service-based design approach.

**Justification for Main Design Decisions**
- The Team Design clearly defines the roles of controllers and services. As previously stated, this will enhance the reusability, maintainability, and scalability of the system.
- Moreover, the consistent design approach will foster better collaboration among team members during the development and testing phases.

## **SUMMARY**
- Discussing the pros and cons of each design helped reveal important elements to include in the final design, while also highlighting aspects to avoid, such as redundancy and circular dependencies.
- This exercise also helped less experienced team members to truly appreciate the UML framework that separates controllers, services, and repositories, which will be helpful for future deliveries.
- The importance of clear separation of concerns in the design became evident, particularly when discussing the maintainability, scalability, and reusability of the system.
