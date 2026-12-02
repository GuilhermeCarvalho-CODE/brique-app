 data class Produto(
   var modelo: String,
   val precoCompra: Double,   
   val gastos: Double,
   val precoVenda: Double
   )
   {val calcularLucro = (precoVenda - (precoCompra + gastos))
   }

 fun main() {
   val ps2 = Produto("PS2", 300.00, 25.00, 500.00)
   println("Lucro: ${ps2.calcularLucro}")
 }
