package aprendizaje_scala

// definimos el main
@main def main_ej2(): Unit = {

  // definimos lista
  val lenguajes = List("Scala", "Java", "Python", "C", "Go", "Kotlin", "Ruby")

  //listar_lenguajes(lenguajes)

  val lista_filtrada = filtrar_min4(lenguajes)
  println(lista_filtrada)

  val lista_completa = make_upper(lista_filtrada)
  println(lista_completa)

}

def filtrar_min4(listado : List[String]) : List[String] = {
  val filtrada = listado.filter(elemento => elemento.length() > 4)
  filtrada
}

def make_upper(listado : List[String]) : List[String] = {
  val lista = listado.map(elemento => elemento.toUpperCase)
  lista
}


def listar_lenguajes(listado : List[String]): Unit = {
  var contador = 0
  for (n <- listado){
     // elementos a recorrer
    println(s"$contador $n")
    contador = contador +1
  }
}