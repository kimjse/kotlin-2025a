package com.kotlinbasics

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.kotlinbasics.ui.theme.KotlinBasicsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KotlinBasicsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        weed02Variadles()
    }
}
private fun week02Functions(){
    /*println("Week 02: Functions")

    fun greet(name: String) = "Hello, $name!"
    println(greet("Android developer"))
    */
    println("== Kotlin Functions")

    fun greet(name: String): String {
        return "Hello, $name!"
    }


    fun add(a: Int, b: Int) = a + b


    fun introduce(name: String, age: Int = 19){
        println("My name is $name abd I'm $age years old")
    }

    println(greet("Kotlin"))
    println("Sum: ${add(5, -71)}")
    introduce("Kim",7)
    introduce("Park")
}
private fun weed02Variadles(){
   /* println("weed02Variadles")

    val courseName = "Mobile Programming"
    //courseName = "IOR Programming"
    var week = 2
    println("Course : $courseName")
    println("Week : $week")
    */
    println("== Kotlin Variadles ==")

    // val(immutable) vs var(mutable)
    val name = "Android"
    var version = 8

    println("Hello $name &version")
    val age: Int =23
    val height: Double = 176.2
    val isStudent: Boolean = false

    println("Age: &age, Hight: $height, Student: $isStudent")

    var nickname: String? = null
    nickname = "juseong"
    println("Nickname: $nickname ${nickname?.length}")
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    KotlinBasicsTheme {
        Greeting("Android")
    }
}