import scala.concurrent.Await
import scala.concurrent.duration._

object main extends App:
  println(s"Task1: Fibonacci 10 = ${Task1.fib(10)}")

  println(s"Task2. Zip code is:  ${Task2.zipCode}")

  println("Task5: ")
  println(s"0  -> ${Task5.describeSign(0)}")
  println(s"5  -> ${Task5.describeSign(1)}")
  println(s"-3 -> ${Task5.describeSign(-1)}")

  val result = Await.result(Task6.computeAsync, 1.second)
  println(s"Task6: $result")
