import scala.annotation.tailrec

object Task1 {
  def fib(n: Int): Vector[Int] = {
    @tailrec
    def loop(remaining: Int, a: Int, b: Int, acc: Vector[Int]): Vector[Int] =
      if (remaining <= 0) acc.reverse
      else loop(remaining - 1, b, a + b, a +: acc)

    if (n < 0) Vector.empty
    else loop(n-1, 1, 1, Vector(0))
  }
}