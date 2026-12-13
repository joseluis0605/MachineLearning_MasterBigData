package aprendizaje_scala

case class Libro (titulo : String, autor : String, pag : Int) {}

def clasificar_libro(libro : Libro) : String = libro match{
  case Libro(titulo, autor, pag) if pag < 100 => s"El libro '${libro.titulo}' es un artículo corto."
  case Libro(titulo, "emma", pag) => "Un clásico del realismo mágico de Emma!"
  case _ => s"El libro '${libro.titulo}' de ${libro.autor} tiene ${libro.pag} páginas."
}

@main def main_ej3(): Unit = {

  val libro1 = Libro("libro1", "emma", 124)
  val libro2 = Libro("libro2", "joseluis", 99)
  val libro3 = Libro("libro3", "piter", 203)

  println(clasificar_libro(libro1))
  println(clasificar_libro(libro2))
  println(clasificar_libro(libro3))

}