package com.example.dashboardapplication

class Login {

    var correctUsername = "1234"
    var correctPassword = "1234"

    fun login() {
        println("Enter the username")
        val inputUsername = readLine()

        println("Enter the password")
        val inputPassword = readLine()

        if (inputUsername == correctUsername && inputPassword == correctPassword) {
            println("Login successful")
        } else {
            println("Login unsuccessful")
        }
    }
}