package org.recursion

import scala.annotation.tailrec
class Tail_Recursion {
  def rec(list:List[Int],n:Int):List[Int]={
    @tailrec
    def loop(remain:List[Int],acc:List[Int]):List[Int]= remain match{
      case Nil=>(n +: acc)
      case head::_ if(n<=head)  => (n+:remain:::acc).sorted
      case head::tail=>loop(tail,head::acc)
    }
    loop(list,Nil)
  }
}
object recurse extends App{
  println(new Tail_Recursion().rec(List(1,2,4,5),3))
}
