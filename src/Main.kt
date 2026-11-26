//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
//    val animals=mutableSetOf<Animal>(
//        Animal("Dog","Bleck",1),
//        Animal("Cat","White",2),
//        Animal("Horse","Brown",5)
//        )
//    animals.add(Animal("Dog","Bleck",2))
//
//    val animalsList=animals.sortedBy { it.name }
//
////    animals.forEach { println(it)}
//    animalsList.forEach { println(it) }

    val jobs=mutableSetOf<Job>(
        Job("Agro Bamk","Kashier",12,4000000,2),
        Job("Super Market","Aperotor",24,5000000,2)
    )
    jobs.add(Job("School","Sequrit",12,2000000,1))

    jobs.forEach { println(it) }
}