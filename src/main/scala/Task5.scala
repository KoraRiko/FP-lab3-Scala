object Task5 {
  def describeSign(n: Int): String = n match {
    case 0 => "Zero"
    case x if x > 0 => "Positive"
    case _ => "Negative"
  }
}
