package com.fixnow.c8_101_a3

fun main() {
    val fruits = mutableListOf("Apple", "Banana", "Orange", "Banana")

    println(fruits)
    println("First fruit: ${fruits[0]}")
    println("Second fruit: ${fruits[1]}")
    fruits.add("Cherry")
    println(fruits)
    fruits.remove("Banana")
    println(fruits)

    fruits[1] = "Pear"
    println(fruits)


    val subjects = setOf("Math", "English", "Math", "Programming", "Programming")
    println(subjects)

    val colors = setOf("Red", "Blue", "Green", "Blue", "Red")
    println("Unique colors: $colors")
    println("Total unique colors: ${colors.size}")

    //Challenge 1
    println("Challenge 1")
    val hobbies = setOf(
        "Reading",
        "Cooking",
        "Hiking",
        "Gardening",
        "Photography",
        "Acting",
        "Photography",
        "Reading"
    )
    println("$hobbies")
    println("Total number of hobbies: ${hobbies.size}")
    // A set is useful in this case because we want to avoid repeated values, we only want every hobby once.


    val student = mapOf(
        "name" to "Jofiel",
        "age" to "21",
        "major" to "Software Engineering"
    )

    println(student)
    println("Student name: ${student["name"]}")
    println("Student major: ${student["major"]}")

    //Challenge 2
    println("Challenge 2")
    val capitals = mapOf(
        "USA" to "Washington D.C.",
        "Mexico" to "Mexico City",
        "France" to "Paris",
        "Japan" to "Tokyo"
    )

    println("The capital from Mexico is ${capitals["Mexico"]}")
    for (country in capitals.keys) {
        println("The capital of $country is ${capitals[country]}")
    }

    //Challenge 3
    println("Challenge 3")
    val favApps = listOf("Tiktok", "Youtube", "Instagram", "Facebook", "WhatsApp")
    val favMovies = setOf("UP", "Cars", "Spiderman 3", "Cars", "Spiderman 3", "Joker")
    val myInfo = mapOf(
        "name" to "Jofiel",
        "age" to "21",
        "city" to "Tijuana",
        "major" to "Software Engineering"
    )

    println("$favApps")
    println("$favMovies")
    println("$myInfo")


    //Immutable List and Mutable list

    //Immutable list example
    val months = listOf("January", "February", "March", "Abril", "May")
    for (month in months) {
        println(month)
    }

    //Challenge 4
    println("Challenge 4")
    val movies = listOf("Puss in Boots 2", "Wall-e", "Spiderman", "Avengers", "The Lion King")
    for (movie in movies) {
        println(movie)
    }
    println("The first movie of the list is ${movies[0]}")
    println("The last movie of the list is ${movies[movies.size - 1]}")

    //Challenge 5 Mutable list
    println("Challenge 5")
    val favFoods = mutableListOf("Pizza", "Spaghetti", "Boneless", "Fries", "Burguer")
        println("$favFoods")

    favFoods.add("Tacos")
        println("$favFoods")

    favFoods.remove("Boneless")
        println("$favFoods")

    favFoods[3] = "Teriyaki"
        println("$favFoods")


    sayHello()
    greetUser("Ana")
    val result = addNumbers(10, 5)
    println(result)
    println(addNumbers(4, 5))

    //Challenge 6
    println("Challenge 6")
    favMovie("Puss in Boots 2")
    greetings("Jofiel")
    println(multiplication(2, 3, 2))
}


    //FUNCTIONS

fun sayHello(){
    println("Hello")
}

fun greetUser(name: String){
    println("Hello, $name")
}

fun addNumbers(number1: Int, number2: Int): Int{
    return number1 + number2
}

// CHALLENGE 6 FUNCTIONS
fun favMovie(movieName: String){
    println("My favorite movie is $movieName")
}

fun greetings(name: String){
    println("Hi $name :) ")
}

fun multiplication(number1: Int, number2: Int, number3: Int): Int{
    return(number1 * number2 * number3)
}