
def myMethod(datos: List[Double]): Double = {
  val promedio = datos.sum / datos.size
  val sumaCuadrados = datos.map(n => math.pow(n - promedio, 2)).sum
  math.sqrt(sumaCuadrados / datos.size)
}
//pregunta 2
def transformarCalificaciones(calificaciones: List[Double], politica: Double => Double): List[Double] = {
  calificaciones.map(politica)
}
val politicaRedondeo: Double => Double = nota => math.round(nota).toDouble
val politicaBonificacion: Double => Double = nota => nota + 1
val politicaReducirAltas: Double => Double = nota =>
  if (nota > 9.5) nota - 0.3 else nota
val politicaIdentidad: Double => Double = nota => nota


//pregunta 3
def generadorSaludo(fraseBase: String): String => String = {
  (nombre: String) => s"$fraseBase, $nombre!"
}








