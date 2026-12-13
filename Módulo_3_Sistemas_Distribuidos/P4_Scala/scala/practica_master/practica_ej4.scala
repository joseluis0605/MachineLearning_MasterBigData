@main def main_practica_ej4() : Unit = {

  // ejercicio 4
  val espar = es_par(3)
  println(espar)

  val factor = factorial(4)
  println(factor)
}

def es_par(numero : Int) : Boolean = {
  numero % 2 == 0
}

def factorial (numero : Int) : Int = {
  if (numero > 1) {
    numero * factorial(numero-1)
  }else{
    1
  }
}