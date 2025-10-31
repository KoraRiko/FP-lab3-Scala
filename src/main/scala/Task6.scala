import scala.concurrent.{Future, ExecutionContext}
import ExecutionContext.Implicits.global

object Task6 {
  def computeAsync: Future[String] = {
    val fa = Future(1)
    val fb = Future(2)
    val fc = Future(3)

    for {
      a <- fa
      b <- fb
      c <- fc
    } yield s"The answer is ${a + b + c}"
  }
}