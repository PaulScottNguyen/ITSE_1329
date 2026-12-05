/*
###############################################
# Program: SetsPractice                       #
# Author: Quoc Bao Nguyen                     #
# Date created: NOV 23 2026                   #
# Last modified date: NOV 23 2026             #
# Last modified by: Quoc Bao Nguyen           #
###############################################
 */
/*======================================================
CONTEXT: A college wants a simple application to
manage students who have joined different campus
clubs. Some student names appear more than once
in the registration records.

Your task is to create a Kotlin program that
stores student names, removes duplicates, compares
club memberships, and updates registration information.
=======================================================*/
//PACKAGES
package Week_14.SetsPractice

//IMPORTS

//CLASSES

//FUNCTIONS

//MAIN
fun main()
{
    //Use setOf() to create the Set.
    val programmingClub = setOf(
        "Alicia", "Marcus", "David",
        "Alicia", "Sarah", "Marcus"
    )
    println(programmingClub)

    println("Alicia" in programmingClub)
    println(programmingClub.contains("James"))
    /*
    Expected output:
    true
    false
     */
    println(programmingClub.contains("Sarah"))

    val roboticsClub = setOf(
        "Marcus", "David", "James", "Emily"
    )

    val allStudents = programmingClub.union(roboticsClub)
    println(allStudents)

    val commonStudents =
        programmingClub.intersect(roboticsClub)

    println(commonStudents)

    val programmingOnly =
        programmingClub.subtract(roboticsClub)

    println(programmingOnly)

    val newMembers = mutableSetOf(
        "Alicia", "Marcus", "David"
    )

    newMembers.add("Grace")
    newMembers.remove("Marcus")
    newMembers.add("Peter")
    newMembers.remove("Alicia")

    println(newMembers)

    val registeredStudents = listOf(
        "David", "Sarah", "David",
        "Emily", "Sarah"
    )

    val uniqueStudents = registeredStudents.toSet()

    println(uniqueStudents)
}
//EOF
