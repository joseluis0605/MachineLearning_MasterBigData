package aprendizaje_scala

@main def main_ej4(): Unit = {

  // creamos un mensaje
  val notificador = new NotificadorEmail("joseluis@gmail.com")

  // enviamos mensaje
  val mensaje = notificador.enviarmensaje("buenos dias mi rey")

}

trait Notificador() {
  // metodo abstracto
  def enviarmensaje(mensaje : String) : Unit
}

class NotificadorEmail (val direccionEmail : String) extends Notificador{
  override def enviarmensaje(mensaje: String): Unit = {
    println(s"Enviando email a ${direccionEmail}: ${mensaje}")
  }
}