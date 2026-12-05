/*
###############################################
# Program: SetsLab                            #
# Author: Quoc Bao Nguyen                     #
# Date created: NOV 23 2026                   #
# Last modified date: NOV 23 2026             #
# Last modified by: Quoc Bao Nguyen           #
###############################################
 */
/*======================================================
CONTEXT: A company offers two training programs:
Cybersecurity Training and Cloud Computing Training.
Some employees attend both programs, while others
register more than once.
Your task is to develop a Kotlin program that manages
training registrations, removes duplicates, compares
employee participation, and updates training records.
=======================================================*/
//PACKAGES
package Week_14.SetsLab

//IMPORTS

//CLASSES

//FUNCTIONS

//MAIN
fun main()
{
    val cybersecurityTraining : Set<String> = setOf(
        "John",
        "Sarah",
        "Michael",
        "John",
        "Emily",
        "Sarah"
    )

    val cloudTraining : Set<String> = setOf(
        "Michael",
        "Emily",
        "David",
        "Grace"
    )

    println("""
        ${cybersecurityTraining}
        ${cloudTraining}
    """.trimIndent())

    println("""
        Use the in keyword:
        ${"John" in cybersecurityTraining}
        ${"Grace" in cybersecurityTraining}
        ${"David" in cloudTraining}
        Use contains():
        ${cybersecurityTraining.contains("John")}
        ${cybersecurityTraining.contains("Grace")}
        ${cloudTraining.contains("David")}
    """.trimIndent())

    println("""
        ${cybersecurityTraining union cloudTraining}
        ${cybersecurityTraining intersect cloudTraining}
        ${cybersecurityTraining subtract cloudTraining}
    """.trimIndent())

    val completedTraining : MutableSet<String> = mutableSetOf(
        "John",
        "Sarah",
        "Michael",
    )

    completedTraining.add("Emily")
    completedTraining.add("David")
    completedTraining.remove("Sarah")
    println(completedTraining)

    val registrationList : List<String> = listOf(
        "John", "Emily", "John", "Grace", "David", "Emily"
    )
    println(registrationList.toSet())
}
//EOF