package aprendizaje_scala

import scala.io.StdIn.readLine

@main def main_ej1(): Unit = {

  saludar()

  val precio = calcularPrecioFinal(100, "VIP")
  println(s"precio final: $precio")

}

def saludar(): Unit = {
  println("Bievenido, introduce tu nombre:")
  val nombre = readLine("escribe aqui: ")
}

def calcularPrecioFinal(precio_producto: Double, tipo_cliente: String): Double = tipo_cliente match {
  case "VIP" => precio_producto * 0.8
  case "MIEMBRO" => precio_producto * 0.9
  case _ => precio_producto * 1
}