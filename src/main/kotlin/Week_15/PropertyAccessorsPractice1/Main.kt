/*
###############################################
# Program: Employee Salary Management System  #
# Author: Quoc Bao Nguyen                     #
# Date created: NOV 25 2026                   #
# Last modified date: NOV 25 2026             #
# Last modified by: Quoc Bao Nguyen           #
###############################################
 */
/*======================================================
CONTEXT: A company needs a simple application to manage
employee salary information.
The application should allow employee salaries to be
updated, but it should prevent negative salary amounts.
It should also provide useful information whenever an
employee's salary is retrieved or modified.
Your task is to develop an Employee Salary Management
System using Kotlin property accessors.
=======================================================*/
//PACKAGES
package Week_15.PropertyAccessorsPractice1
//IMPORTS

//CLASSES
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
        set(value) {
            if (value >= 0) {
                field = value
                println("Salary updated successfully.")
            } else {
                println("Invalid salary. Salary cannot be negative.")
            }
        }
    val monthlySalary: Double
        get() = salary / 12.0

    val salaryCategory: String
        get()
        {
            if (salary < 50000){
                return "Entry Salary"
            }
            else if (salary >= 50000 && salary <= 79999){
                return "Medium Salary"
            }
            else return "High Salary"
        }
}

//FUNCTIONS

//MAIN
fun main()
{
    println("Employee Salary Management System")

    val employee = Employee(
        101,
        "Alicia Johnson",
        50000
    )

    println(employee.salary)

    println("Employee: ${employee.name}")
    println("Salary: ${employee.salary}")

    employee.salary = 55000

    println("Updated Salary: ${employee.salary}")

    employee.salary = 60000

    println(employee.salary)

    employee.salary = 40000

    println(employee.salary)

    employee.salary = -5000

    println(employee.salary)

    println("Monthly Salary: ${employee.monthlySalary}")

    println("""
        ${employee.salaryCategory}
    """.trimIndent())
}
//EOF
