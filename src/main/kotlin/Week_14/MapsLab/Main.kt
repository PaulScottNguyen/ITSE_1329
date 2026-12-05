/*
###############################################
# Program: MapsLab                            #
# Author: Quoc Bao Nguyen                     #
# Date created: NOV 23 2026                   #
# Last modified date: NOV 23 2026             #
# Last modified by: Quoc Bao Nguyen           #
###############################################
 */
/*======================================================
CONTEXT: A company needs a simple application to
maintain employee salary records.
Each employee has a unique employee ID associated with
an annual salary.
Your task is to develop a Kotlin program that stores
employee salaries, retrieves salary information, updates
employee records, and handles missing employee IDs.
=======================================================*/
//PACKAGES
package Week_14.MapsLab

//IMPORTS

//CLASSES

//FUNCTIONS

//MAIN
fun main()
{
    val employeeSalaries : Map<Int, Int> = mapOf(
        101 to 55000,
        102 to 62000,
        103 to 48000,
        104 to 70000,
    )
    println(employeeSalaries)
    println("""
        ${employeeSalaries[101]}
        ${employeeSalaries[103]}
    """.trimIndent())

    for ((employeeID : Int, employeeSalary : Int) in employeeSalaries)
    {
        println("Employee ID: $employeeID, Salary: ${employeeSalary}")
    }

    val updatedSalaries : MutableMap<Int, Int> = mutableMapOf(
        201 to 50000,
        202 to 60000,
        203 to 65000
    )

    updatedSalaries[202] = 63000
    updatedSalaries[204] = 72000
    updatedSalaries.remove(201)
    println(updatedSalaries)

    println("""
        ${updatedSalaries[999]}
        ${updatedSalaries.getOrDefault(999,0)}
    """.trimIndent())
}
//EOF
