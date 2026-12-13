package aprendizaje_scala

// Vas a crear un programa en el paquete ejercicio_tienda que simule
// la compra de un usuario, calcule impuestos, aplique descuentos dinámicos y genere una factura formateada.


case class Articulo (id : Int, nombre : String, precio : Double, categoria : String) {

}

case class Item_Carrito (articulo : Articulo, cantidad : Int) {

}

trait Promocion () {
  def aplicar_descuento(listado_carrito : List[Item_Carrito]) : Double
}

class DescuentoPorCategoria (categoria : String, porcentaje : Double) extends Promocion {

  override def aplicar_descuento(listado_carrito: List[Item_Carrito]): Double = {
    // Debe buscar todos los artículos en el carrito que pertenezcan a
    // esa categoría, calcular su subtotal y aplicarles el porcentaje de descuento.

    var nuevo_listado = List()
    for (item <- listado_carrito){
      // buscamos articulos de esa categoria
      var valor_nuevo = if (item.articulo.categoria == categoria){
        item.articulo.precio * (1.0 - porcentaje)
      }else{
        item.articulo.precio
      }
    }

    0
  }
}






@main def main_ej_carrito() : Unit = {

}