Practice Lab 1 — Sets: Student Club Membership
Not Graded
Objective
Practice creating and working with Kotlin Sets to manage collections of unique values.

By completing this lab, you will learn how to:

Create read-only and mutable Sets.

Remove duplicate values automatically.

Check whether an element exists using in and contains().

Use union(), intersect(), and subtract().

Add and remove elements from a mutable Set.

Convert a List into a Set.

Scenario
A college wants a simple application to manage students who have joined different campus clubs. Some student names appear more than once in the registration records.

Your task is to create a Kotlin program that stores student names, removes duplicates, compares club memberships, and updates registration information.

Part 1 — Create the Kotlin Project
Open IntelliJ IDEA.

Create a Kotlin package named SetsPractice.

Create a Kotlin file named Main.kt.

Add the following code:

package SetsPractice

fun main() {

}
Part 2 — Create a Read-Only Set
Inside main(), create a Set named programmingClub containing these student names:

Alicia

Marcus

David

Alicia

Sarah

Marcus

Use setOf() to create the Set.

val programmingClub = setOf(
"Alicia", "Marcus", "David",
"Alicia", "Sarah", "Marcus"
)

println(programmingClub)
Run the program.

Questions:

How many unique names are displayed?

Why are Alicia and Marcus displayed only once?

What is the purpose of setOf()?

Part 3 — Check Set Membership
Use the in keyword to check whether Alicia belongs to the programming club.

println("Alicia" in programmingClub)
Use contains() to check whether James belongs to the club.

println(programmingClub.contains("James"))
Expected output:

true
false
Task: Add another statement to check whether Sarah belongs to the club.

Part 4 — Compare Two Sets
Create another Set named roboticsClub.

val roboticsClub = setOf(
"Marcus", "David", "James", "Emily"
)
Task A — Union

Use union() to display all unique students who belong to either club.

val allStudents = programmingClub.union(roboticsClub)
println(allStudents)
Task B — Intersection

Use intersect() to display students who belong to both clubs.

val commonStudents =
programmingClub.intersect(roboticsClub)

println(commonStudents)
Task C — Difference

Use subtract() to display students who belong to the programming club but not the robotics club.

val programmingOnly =
programmingClub.subtract(roboticsClub)

println(programmingOnly)
Part 5 — Create a Mutable Set
Create a mutable Set named newMembers.

val newMembers = mutableSetOf(
"Alicia", "Marcus", "David"
)
Add a new student named Grace.

newMembers.add("Grace")
Remove Marcus.

newMembers.remove("Marcus")
Display the updated Set.

println(newMembers)
Task: Add a student named Peter, then remove Alicia. Display the final Set.

Part 6 — Convert a List into a Set
Create a List containing duplicate student names.

val registeredStudents = listOf(
"David", "Sarah", "David",
"Emily", "Sarah"
)
Convert the List into a Set using toSet().

val uniqueStudents = registeredStudents.toSet()

println(uniqueStudents)
Question: How does converting a List into a Set help remove duplicate registration records?

Part 7 — Run and Verify
Run the application in IntelliJ IDEA.

Verify that:

Duplicate student names are removed.

Membership checks produce the correct Boolean results.

Union combines unique members from both clubs.

Intersection identifies students who belong to both clubs.

Difference identifies members who belong to only one selected club.

Mutable Sets allow elements to be added and removed.

Converting a List into a Set removes duplicates.

Practice Lab Complete.

Week 14 Lab Assignment 1 — Sets: Employee Training Registration
Graded · 2.5 Points
Objective
Demonstrate your understanding of Kotlin Sets by creating and managing employee training registration records.

Scenario
A company offers two training programs: Cybersecurity Training and Cloud Computing Training.

Some employees attend both programs, while others register more than once.

Your task is to develop a Kotlin program that manages training registrations, removes duplicates, compares employee participation, and updates training records.

Part 1 — Create the Project
Create a Kotlin package named SetsLab.

Create a Kotlin file named Main.kt.

Part 2 — Create Employee Training Sets
Create a read-only Set named cybersecurityTraining using setOf().

Include the following names:

John

Sarah

Michael

John

Emily

Sarah

Create another Set named cloudTraining with these names:

Michael

Emily

David

Grace

Display both Sets.

Requirements:

Use setOf() to create both Sets.

Allow Kotlin to remove duplicate names automatically.

Display both Sets using println().

Part 3 — Check Training Membership
Use the in keyword and contains() to perform the following checks:

Determine whether John is enrolled in Cybersecurity Training.

Determine whether Grace is enrolled in Cybersecurity Training.

Determine whether David is enrolled in Cloud Training.

Display the results.

Part 4 — Perform Set Operations
Using the two training Sets, perform the following:

Union: Display all unique employees registered for at least one training program.

Intersection: Display employees registered for both training programs.

Difference: Display employees registered for Cybersecurity Training but not Cloud Training.

Use the appropriate Kotlin Set functions.

Part 5 — Create and Modify a Mutable Set
Create a mutable Set named completedTraining containing:

John

Sarah

Michael

Perform the following operations:

Add Emily to the Set.

Add David to the Set.

Remove Sarah from the Set.

Display the updated Set.

Use mutableSetOf() and the appropriate functions.

Part 6 — Remove Duplicate Registrations
Create a List named registrationList containing:

John, Emily, John, Grace, David, Emily
Convert the List into a Set using toSet().

Display the unique employee names.

Part 7 — Run and Verify
Run the application in IntelliJ IDEA.

Verify that:

Sets do not contain duplicate names.

Membership checks return correct results.

Set operations produce the correct collections.

Mutable Sets allow adding and removing employees.

List conversion removes duplicate registrations.

Submission Requirements
Submit in Brightspace D2L:

Main.kt containing your completed Kotlin code.

Screenshot showing successful execution and output.

Grading Rubric
Criteria

Points

Correct creation of read-only Sets and removal of duplicates

0.50

Correct membership checks using in and contains()

0.40

Correct union, intersection, and difference operations

0.75

Correct use of mutableSetOf() to add and remove elements

0.50

Correct List-to-Set conversion

0.20

Screenshot showing successful execution

0.15

Total

2.50

Week 14 Lab Assignment 2 — Maps: Employee Salary Directory
Graded · 2.5 Points
Objective
Demonstrate your understanding of Kotlin Maps by storing, retrieving, updating, and displaying employee salary information using key-value pairs.

Scenario
A company needs a simple application to maintain employee salary records.

Each employee has a unique employee ID associated with an annual salary.

Your task is to develop a Kotlin program that stores employee salaries, retrieves salary information, updates employee records, and handles missing employee IDs.

Part 1 — Create the Project
Create a Kotlin package named MapsLab.

Create a Kotlin file named Main.kt.

Part 2 — Create an Employee Salary Map
Create a read-only Map named employeeSalaries using mapOf().

Use the following information:

Employee ID

Annual Salary

101

$55,000

102

$62,000

103

$48,000

104

$70,000

Requirements:

Use employee IDs as Int keys.

Use annual salaries as Int values.

Display the entire Map.

Part 3 — Retrieve Employee Salaries
Using square brackets [], retrieve and display the salaries for:

Employee ID 101.

Employee ID 103.

Display the results using println().

Part 4 — Display Keys and Values
Use the appropriate Map properties to:

Display all employee IDs.

Display all employee salaries.

Part 5 — Loop Through Employee Records
Use a for loop to display each employee ID and salary.

Your output should be similar to:

Employee ID: 101, Salary: $55000
Employee ID: 102, Salary: $62000
Employee ID: 103, Salary: $48000
Employee ID: 104, Salary: $70000
Part 6 — Create and Modify a Mutable Map
Create a mutable Map named updatedSalaries containing:

Employee ID

Annual Salary

201

$50,000

202

$60,000

203

$65,000

Perform the following operations:

Update employee 202's salary to $63,000.

Add employee 204 with a salary of $72,000.

Remove employee 201.

Display the updated Map.

Use mutableMapOf() and the appropriate Map operations.

Part 7 — Handle Missing Employee IDs
Attempt to retrieve the salary for employee 999 from employeeSalaries.

Task A: Use square brackets to retrieve the salary and display the result.

Task B: Use getOrDefault() to return 0 when the employee ID does not exist.

Expected output:

null
0
Part 8 — Run and Verify
Run the program in IntelliJ IDEA.

Verify that:

Employee IDs and salaries are stored correctly.

Salaries can be retrieved using employee IDs.

Map keys and values can be displayed.

Employee records can be displayed using a loop.

A mutable Map allows salaries to be updated and employees to be added or removed.

Missing employee IDs are handled correctly.

Submission Requirements
Submit in Brightspace D2L:

Main.kt containing your completed Kotlin code.

Screenshot showing successful execution and output.

Grading Rubric
Criteria

Points

Correct creation of employeeSalaries using mapOf()

0.40

Correct retrieval of salaries using keys

0.40

Correct display of Map keys and values

0.30

Correct iteration through employee records

0.40

Correct use of mutableMapOf() to add, update, and remove entries

0.60

Correct handling of missing keys using getOrDefault()

0.25

Screenshot showing successful execution

0.15

Total

2.50

