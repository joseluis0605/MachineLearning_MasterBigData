import scala.collection.mutable.ArrayBuffer
import scala.io.StdIn.readLine

// Ejercicio 1: Calcular los factores primos de un número.
def calculo_factor_primo(numero : Int) : ArrayBuffer[Int] = {
  // definimos listado con tipo ArrayBuffer mutable
  val listado_numeros = ArrayBuffer[Int](1)
  // definimos divisor
  var divisor : Int = 2
  // definimos numero
  var actual = numero

  while (actual >= 2){
    if (actual % divisor == 0 ){
      listado_numeros += divisor
      actual = actual / divisor
    }else{
      divisor = divisor + 1
    }
  }
  listado_numeros
}


@main def main_practica_ej1() : Unit = {

  // ejercicio 1
  val valor = calculo_factor_primo(6)
  println(valor)
}