case class Person(name: String, surname: String, address: Option[Address])
case class Address(street: String, city: String, country: String, zipCode: String)

object Task2 {
  val p2 = Some(Person("John", "Catsvill",
    Some(Address("Lauvas iela 2 ", "Riga", "LV", "1003"))))

  def zipCode: Option[String] =
    p2.flatMap(_.address.map(_.zipCode))
}

