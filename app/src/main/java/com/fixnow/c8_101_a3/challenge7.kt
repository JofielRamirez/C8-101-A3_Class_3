package com.fixnow.c8_101_a3

fun main(){
    println("How much does the product cost?")
    val productPrice = readLine()!!.toDouble()

    println("How many products do you want to buy?")
    val numberItems = readLine()!!.toInt()

    println("How much is going to be the discount?")
    val discount = readLine()!!.toInt()

    val subtotal = calSubtotal(productPrice, numberItems)
    println("Subtotal without discount is: $subtotal")
    val discountAmount = calDiscount(subtotal, discount)
    println("Your going to save: $discountAmount")
    val total = calTotal(subtotal, discountAmount)
    println("In total you will pay: $total")
}

fun calSubtotal(productPrice: Double, numberItems: Int) : Double{
    return productPrice * numberItems
}

fun calDiscount(subtotal: Double, discount: Int) : Double{
    return subtotal * (discount / 100.0)
}

fun calTotal(subtotal: Double, discount: Double) : Double{
    return subtotal - discount
}