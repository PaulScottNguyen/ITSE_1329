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
CONTEXT: A college needs a Student Course Enrollment
System.
Each course has a maximum number of students who
can register.
The system should track the current number of enrolled
students, calculate available seats, and prevent students
from registering when a course is full.
Your task is to create a Kotlin program that manages
course enrollment using property accessors.
=======================================================*/
//PACKAGES
package Week_15.PropertyAccessorsPractice2
//IMPORTS

//CLASSES
class Course(
    val courseId: String,
    val courseName: String,
    val maximumStudents: Int
) {
    var enrolledStudents: Int = 0
        private set
    fun enrollStudent() {
        if (enrolledStudents < maximumStudents) {
            enrolledStudents++
            println("Student enrolled successfully.")
        } else {
            println("Course is full.")
        }
    }
    val availableSeats: Int
        get() = maximumStudents - enrolledStudents
    val isFull: Boolean
        get() = enrolledStudents >= maximumStudents

    fun dropStudent() {
        if (enrolledStudents > 0) {
            enrolledStudents--
            println("Student dropped successfully.")
        } else {
            println("No students to drop.")
        }
    }
}

//FUNCTIONS

//MAIN
fun main()
{
    println("Student Course Enrollment System")
    val course = Course(
        "CS101",
        "Introduction to Programming",
        3
    )
    //course.enrolledStudents = 2

    println(course.enrolledStudents)
    course.enrollStudent()
    course.enrollStudent()
    course.enrollStudent()
    course.enrollStudent()
    println("Total Enrolled: ${course.enrolledStudents}")

    val newCourse = Course(
        "CS102",
        "Kotlin Programming",
        5
    )

    println("Available Seats: ${newCourse.availableSeats}")

    newCourse.enrollStudent()
    newCourse.enrollStudent()

    println("Available Seats: ${newCourse.availableSeats}")

    println("Course Full: ${newCourse.isFull}")

    newCourse.enrollStudent()
    newCourse.enrollStudent()
    newCourse.enrollStudent()

    println("Course Full: ${newCourse.isFull}")

    newCourse.dropStudent()

    println("Enrolled: ${newCourse.enrolledStudents}")
    println("Available Seats: ${newCourse.availableSeats}")
    println("Course Full: ${newCourse.isFull}")
}
//EOF