Practice Lab 1 – Property Accessors: Employee Salary Management System
Not Graded
Estimated Completion Time: 35–45 minutes
Development Environment: IntelliJ IDEA – Kotlin

Objective
Practice creating Kotlin classes that use custom property accessors to control how information is retrieved and updated.

By completing this lab, you will learn how to:

Create a Kotlin class with mutable and read-only properties.

Understand how Kotlin automatically provides getters and setters.

Create a custom getter using get().

Create a custom setter using set(value).

Use the field keyword to access the backing field.

Validate values before updating a property.

Use property accessors to perform additional operations when values are accessed or changed.

Scenario
A company needs a simple application to manage employee salary information.

The application should allow employee salaries to be updated, but it should prevent negative salary amounts. It should also provide useful information whenever an employee's salary is retrieved or modified.

Your task is to develop an Employee Salary Management System using Kotlin property accessors.

Part 1 – Create the Kotlin Project
Step 1: Open IntelliJ IDEA
Open IntelliJ IDEA.

Open your existing Kotlin project or create a new Kotlin/JVM project.

In the src/main/kotlin folder, create a package named PropertyAccessorsPractice1.

Inside the package, create a Kotlin file named Main.kt.

Step 2: Add the Main Function
Add the following code:

package PropertyAccessorsPractice1

fun main() {
println("Employee Salary Management System")
}
Step 3: Run the Program
Click the green Run button next to main().

Expected output:

Employee Salary Management System
Part 2 – Create an Employee Class
Step 1: Define the Class
Above the main() function, create a class named Employee.

class Employee(
val employeeId: Int,
val name: String,
var salary: Int
)
Explanation:

employeeId is a read-only property declared using val.

name is also a read-only property.

salary is a mutable property declared using var.

Kotlin automatically provides a getter for each readable property and a setter for a mutable property.

Step 2: Create an Employee Object
Inside main(), add:

val employee = Employee(
101,
"Alicia Johnson",
50000
)

println("Employee: ${employee.name}")
println("Salary: ${employee.salary}")
Expected output:

Employee: Alicia Johnson
Salary: 50000
Step 3: Modify the Salary
Add:

employee.salary = 55000

println("Updated Salary: ${employee.salary}")
Expected output:

Updated Salary: 55000
Practice Question: Why can the salary property be modified while the name and employeeId properties cannot be reassigned?

Part 3 – Create a Custom Getter
A getter controls what happens when a property is read.

Step 1: Modify the Employee Class
Replace the existing Employee class with:

class Employee(
val employeeId: Int,
val name: String,
initialSalary: Int
) {
var salary: Int = initialSalary
get() {
println("Getting employee salary...")
return field
}
}
Step 2: Understand the Getter
The getter:

get() {
println("Getting employee salary...")
return field
}
performs two operations:

Displays a message indicating that the salary is being retrieved.

Returns the current salary from the backing field.

The keyword field represents the stored value of the property.

Step 3: Test the Getter
Inside main(), use:

val employee = Employee(
101,
"Alicia Johnson",
50000
)

println(employee.salary)
Expected output:

Getting employee salary...
50000
Notice that the getter runs automatically when employee.salary is accessed.

Practice Task
Modify the getter message to display:

Retrieving salary information...
Run the program again.

Part 4 – Create a Custom Setter
A setter controls what happens when a mutable property is assigned a value.

Step 1: Add a Setter
Modify the salary property:

var salary: Int = initialSalary
get() {
println("Getting employee salary...")
return field
}
set(value) {
println("Updating salary to $value")
field = value
}
Step 2: Understand the Setter
The setter contains:

set(value)
The parameter value represents the new value assigned to the property.

For example:

employee.salary = 60000
causes the setter to receive 60000.

The statement:

field = value
updates the stored salary.

Step 3: Test the Setter
Inside main(), add:

employee.salary = 60000

println(employee.salary)
Expected output:

Updating salary to 60000
Getting employee salary...
60000
Practice Question
What would happen if you wrote salary = value inside the setter instead of field = value?

Answer: It would call the setter again, causing repeated recursive calls instead of directly updating the backing field.

Part 5 – Validate Salary Using a Setter
A custom setter can validate information before allowing it to be stored.

Step 1: Modify the Setter
Replace the existing setter with:

set(value) {
if (value >= 0) {
field = value
println("Salary updated successfully.")
} else {
println("Invalid salary. Salary cannot be negative.")
}
}
Step 2: Test a Valid Salary
Inside main(), add:

employee.salary = 65000

println(employee.salary)
Expected output:

Salary updated successfully.
Getting employee salary...
65000
Step 3: Test an Invalid Salary
Add:

employee.salary = -5000

println(employee.salary)
Expected output:

Invalid salary. Salary cannot be negative.
Getting employee salary...
65000
Notice that the salary remains 65000.

The setter prevents the invalid value from replacing the existing salary.

Important: A setter validates later assignments, but it does not automatically validate the property's initialization. In a production application, the initial salary must also be validated, for example, by using require(initialSalary >= 0) in an init block.

Part 6 – Create a Computed Property
A computed property produces a value using a getter rather than storing a separate value.

Step 1: Add a Monthly Salary Property
Inside the Employee class, add:

val monthlySalary: Int
get() = salary / 12
Step 2: Display Monthly Salary
Inside main(), add:

println("Monthly Salary: ${employee.monthlySalary}")
If the annual salary is 65000, expected output is:

Getting employee salary...
Monthly Salary: 5416
Because salary is an Int, integer division removes the fractional part.

Explanation
The monthlySalary property:

Uses val because it cannot be directly assigned.

Uses a custom getter to calculate the result.

Does not need its own backing field.

Automatically reflects changes in the annual salary.

Practice Task
Change the monthly salary property to return a Double:

val monthlySalary: Double
get() = salary / 12.0
Run the program and observe the difference.

Part 7 – Independent Practice Challenge
Modify the Employee class to include a new property named:

salaryCategory

The property should use a custom getter to return a String based on the annual salary:

Annual Salary

Category

$80,000 or more

High Salary

$50,000–$79,999

Medium Salary

Below $50,000

Entry Salary

Requirements:

Create a read-only computed property named salaryCategory.

Use get() with an if / else if / else expression.

Return the correct category based on the employee's salary.

Display the category in main().

Test with salaries of 90000, 65000, and 40000.

Expected results:

90000 -> High Salary
65000 -> Medium Salary
40000 -> Entry Salary

Practice Lab 2 – Property Accessors: Student Course Enrollment System
Not Graded
Estimated Completion Time: 40–50 minutes
Development Environment: IntelliJ IDEA – Kotlin

Objective
Build on the concepts learned in Practice Lab 1 by creating Kotlin classes that use property accessors to control access to student enrollment information.

By completing this lab, you will learn how to:

Create classes with read-only and mutable properties.

Create properties with private setters.

Use member functions to control updates.

Create computed properties using custom getters.

Calculate information dynamically from existing class properties.

Protect class information from unwanted changes.

Scenario
A college needs a Student Course Enrollment System.

Each course has a maximum number of students who can register.

The system should track the current number of enrolled students, calculate available seats, and prevent students from registering when a course is full.

Your task is to create a Kotlin program that manages course enrollment using property accessors.

Part 1 – Create the Project
Step 1: Open IntelliJ IDEA
Open IntelliJ IDEA.

Create or open a Kotlin/JVM project.

Create a package named PropertyAccessorsPractice2.

Create a Kotlin file named Main.kt.

Step 2: Add the Main Function
package PropertyAccessorsPractice2

fun main() {
println("Student Course Enrollment System")
}
Run the program.

Expected output:

Student Course Enrollment System
Part 2 – Create a Course Class
Step 1: Define the Class
Above main(), create:

class Course(
val courseId: String,
val courseName: String,
val maximumStudents: Int
) {
var enrolledStudents: Int = 0
}
Step 2: Create a Course Object
Inside main(), add:

val course = Course(
"CS101",
"Introduction to Programming",
3
)

println("Course: ${course.courseName}")
println("Maximum Students: ${course.maximumStudents}")
println("Enrolled Students: ${course.enrolledStudents}")
Expected output:

Course: Introduction to Programming
Maximum Students: 3
Enrolled Students: 0
Step 3: Modify Enrollment
Add:

course.enrolledStudents = 2

println(course.enrolledStudents)
Expected output:

2
Practice Question
What is the problem with allowing any part of the program to directly change enrolledStudents?

For example:

course.enrolledStudents = 100
This would allow enrollment to exceed the maximum capacity.

Part 3 – Create a Private Setter
A private setter prevents code outside the class from directly modifying a property.

Step 1: Modify enrolledStudents
Replace:

var enrolledStudents: Int = 0
with:

var enrolledStudents: Int = 0
private set
Step 2: Understand private set
The property can still be read outside the class:

println(course.enrolledStudents)
However, the following is no longer allowed:

course.enrolledStudents = 2
Kotlin will produce a compile-time error because the setter is private.

Remove or comment out the direct assignment before running your program again.

Step 3: Why Use a Private Setter?
A private setter allows the Course class to control how enrollment changes.

This is useful because the class can enforce enrollment rules instead of trusting other parts of the program to update values correctly.

Part 4 – Create an Enrollment Function
Step 1: Add a Member Function
Inside the Course class, add:

fun enrollStudent() {
if (enrolledStudents < maximumStudents) {
enrolledStudents++
println("Student enrolled successfully.")
} else {
println("Course is full.")
}
}
Step 2: Understand the Code
The function checks whether the course has available seats.

If enrollment is below the maximum, the function increases enrolledStudents by one.

If the course is full, it displays a message and does not increase enrollment.

Step 3: Test the Function
Inside main(), add:

course.enrollStudent()
course.enrollStudent()
course.enrollStudent()
course.enrollStudent()
Expected output:

Student enrolled successfully.
Student enrolled successfully.
Student enrolled successfully.
Course is full.
Step 4: Display Enrollment
Add:

println("Total Enrolled: ${course.enrolledStudents}")
Expected output:

Total Enrolled: 3
Practice Question
Why can the enrollStudent() function modify enrolledStudents even though its setter is private?

Part 5 – Create a Computed Property for Available Seats
Step 1: Add availableSeats
Inside the Course class, add:

val availableSeats: Int
get() = maximumStudents - enrolledStudents
Step 2: Understand the Getter
The availableSeats property calculates the remaining seats each time it is accessed.

It does not store a separate value.

For example, if the maximum is 3 and two students are enrolled:

Available Seats = 3 - 2 = 1
Step 3: Test the Property
Create a new course in main():

val newCourse = Course(
"CS102",
"Kotlin Programming",
5
)

println("Available Seats: ${newCourse.availableSeats}")

newCourse.enrollStudent()
newCourse.enrollStudent()

println("Available Seats: ${newCourse.availableSeats}")
Expected output:

Available Seats: 5
Student enrolled successfully.
Student enrolled successfully.
Available Seats: 3
Part 6 – Create a Computed Boolean Property
A computed property can also return a Boolean value.

Step 1: Add isFull
Inside the Course class, add:

val isFull: Boolean
get() = enrolledStudents >= maximumStudents
Step 2: Understand the Getter
The property returns:

true when the course has reached its maximum enrollment.

false when seats are still available.

Step 3: Test the Property
Inside main(), add:

println("Course Full: ${newCourse.isFull}")
Expected output:

Course Full: false
Enroll three more students:

newCourse.enrollStudent()
newCourse.enrollStudent()
newCourse.enrollStudent()
Then display:

println("Course Full: ${newCourse.isFull}")
Expected output:

Course Full: true
Practice Question
What is the advantage of using an isFull property instead of repeatedly writing:

enrolledStudents >= maximumStudents
throughout the application?

Part 7 – Add a Drop Student Function
Step 1: Create the Function
Inside the Course class, add:

fun dropStudent() {
if (enrolledStudents > 0) {
enrolledStudents--
println("Student dropped successfully.")
} else {
println("No students to drop.")
}
}
Step 2: Test the Function
Inside main(), add:

newCourse.dropStudent()

println("Enrolled: ${newCourse.enrolledStudents}")
println("Available Seats: ${newCourse.availableSeats}")
println("Course Full: ${newCourse.isFull}")
Expected output:

Student dropped successfully.
Enrolled: 4
Available Seats: 1
Course Full: false
Explanation
The dropStudent() function allows enrollment to decrease without permitting negative student counts.

Notice that both availableSeats and isFull automatically reflect the updated enrollment.

Part 8 – Independent Practice Challenge
Extend your Course class by adding a computed property named:

enrollmentStatus

The property should return a String based on the following rules:

Condition

Expected Status

No students enrolled

No Students Enrolled

Enrollment below maximum

Registration Open

Enrollment reaches maximum

Course Full

Requirements:

Create a read-only property named enrollmentStatus.

Use a custom getter.

Use an if / else if / else expression.

Return the correct message based on the current enrollment.

Display the enrollment status after adding and dropping students.

Example output:

Course: Kotlin Programming
Enrollment Status: No Students Enrolled

Student enrolled successfully.
Enrollment Status: Registration Open

Student enrolled successfully.
Student enrolled successfully.
Course Full.

Enrollment Status: Course Full
For this test, use a course capacity of 3.