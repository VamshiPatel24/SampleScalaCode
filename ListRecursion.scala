package org.recursion

object listrecursion extends App{
  val rec= new Rec().factorial(3)
  println(rec)
}
class Rec() {
  def factorial(n: Int): Int = {
    def loop(x: Int, acc: Int): Int = {
      if (x == 0) acc
      else loop(x - 1, x * acc) // Tail call is the last thing
    }

    loop(n, 1)

  }
}
