package aprendizaje_scala

@main def main_ej5(): Unit = {

  val vector = (1 to 10).toVector

  val pares = vector.filter(x => x % 2 == 0)
  val impares = vector.filter(x => x % 2 != 0)

  val sum_pares = pares.sum
  println(pares)
  println(sum_pares)

  val sum_impares = impares.sum
  println(impares)
  println(sum_impares)
}