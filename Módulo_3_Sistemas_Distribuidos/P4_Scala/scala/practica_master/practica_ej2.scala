package practica_master
import scala.collection.mutable.ArrayBuffer
import scala.io.StdIn.readLine

// Ejercicio 2: Implementar las siguientes clases y métodos:
// ▪ Crear una clase Figura con dos atributos (x, y). Método que permita mover la figura.
// ▪ Crear una clase Rect para representar rectángulos. Atributos a (ancho) y b (altura).
// ▪ Crear una clase Círculo para representar círculos. Atributo r (radio).
// ▪ Crear método Área para calcular el área.
// ▪ Crear método Áreas que calcula el área de una lista de figuras.

trait Figura (var eje_x : Int, var eje_y : Int) {
  // Atributos de la clase
  // eje_x : Int
  //eje_y : Int

  // funcion mover figura
  def mover_figura(posicion : Int): Unit = {
    eje_x = eje_x + posicion
    eje_y = eje_y + posicion
    println(s"posicion actual: x=${eje_x}, y=${eje_y}")
  }
  def calcular_area() : Unit
}

class Rect (val base : Int, val altura : Int, eje_x : Int, eje_y : Int) extends Figura( eje_x : Int, eje_y : Int) {
  // Atributos de la clase
  // ancho : Int
  // largo : Int

  override def calcular_area(): Unit = {
    val area = base * altura
    println(s"area del rectangulo: base: ${base} x altura: ${altura} = ${area}")
  }
}

class Circ (val radio : Double, eje_x : Int, eje_y : Int) extends Figura (eje_x, eje_y) {
  // Atributos de la clase
  // radio : Double

  override def calcular_area(): Unit = {
    val area = radio * radio * 3.14
    println(s"area del circulo: radio: ${radio}^2 x pi: 3.14 = ${area}")
  }
}

class Gestor_Figuras (val lista_figuras : List[Figura]) {
  // atributos de la clase
  // listado de figuras

  def calcular_areas() : Unit ={
    for (figura <- lista_figuras){
      figura match {
        case figura: Rect => figura.calcular_area()
        case figura: Circ => figura.calcular_area()
        case _ => println("Figura desconocida")
      }
    }
  }

}

@main def main_practica_ej2() : Unit = {

  // ejercicio 2
  val rectangulo1 = new Rect(3,2,0,0)
  val ciculo1 = new Circ(2,0,0)

  val lista_figuras = List[Figura](rectangulo1, ciculo1)
  val gestor_Figuras = new Gestor_Figuras(lista_figuras)

  gestor_Figuras.calcular_areas()
}
