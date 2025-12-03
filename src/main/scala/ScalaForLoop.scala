package org.sahil

object ScalaForLoop extends App {

  val myList = List(1,2,3,4,5)

  println("For loop running...\n")
  for(num <- myList){
    println(num)
  }

}
