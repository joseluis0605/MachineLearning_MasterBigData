// 3. Modelar un sistema de clases para representar cursos con alumnos:
// a. Una clase curso compuesta por:
//      ▪ Nombre del curso.
//      ▪ Lista de alumnos.
//  b. Una clase alumno compuesta por:
//      ▪ id del alumno.
//      ▪ Nota del alumno.
//  c. Definir métodos de curso:
//      ▪ getNota (id)
//      ▪ ponNota (id, nota)
//      ▪ Media


class Curso (val nombre_curso : String, val lista_alumnos : List[Alumno]) {
  // atributos de la clase
  // nombre_curso : string
  // lista de alumnos : List[alumno]

  def get_nota (id : Int) : Unit ={
    var nota : Double = -1
    for (alumno <- lista_alumnos){
      if (alumno.id_alumno == id){
        nota = alumno.nota
      }
    }
    println(s"id: ${id} nota: ${nota}")
  }

  def ponNota (id : Int, nota : Int):Unit = {
    for (alumno <- lista_alumnos){
      if (alumno.id_alumno == id){
        alumno.cambiar_nota(nota)
      }
    }
    println("nota actualizada")
  }

  def nota_media():Unit={
    var media = 0.0
    val n_alumnos = lista_alumnos.length
    for (alumno <- lista_alumnos){
      media = media + alumno.nota
    }
    println(s"media clase: ${media/lista_alumnos.length}")
  }
}

class Alumno (val id_alumno : Int, var nota : Int = 0) {

  def cambiar_nota(nota_nueva: Int): Unit = {
    nota = nota_nueva
  }
}

@main def main_practica_ej3() : Unit = {

  // ejercicio 3
  // creamos alumnos
  val alumno1 = new Alumno(1) // creamos solo con el id, no conocemos la nota
  val alumno2 = new Alumno(2)
  val alumno3 = new Alumno(3)
  val alumno4 = new Alumno(4)

  val curso = new Curso("1 bachillerato", List[Alumno](alumno1, alumno2,alumno3,alumno4))

  // por defecto la nota inicial es 0
  curso.nota_media()

  curso.ponNota(1, 9)
  curso.ponNota(2, 6)
  curso.ponNota(3, 10)
  curso.ponNota(4, 2)

  curso.nota_media()

  curso.get_nota(3)

  curso.ponNota(3,2)
  curso.get_nota(3)

}


