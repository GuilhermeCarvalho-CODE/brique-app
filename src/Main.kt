 data class Produto(
   val modelo: String,
   val precoCompra: Double,   
   val gastos: Double,
   val precoVenda: Double
   
   {val calcularLucro = (precoVenda - (precoCompra + gastos))
   )}

 fun main() {
   val ps2 = Produto(/* use os dados reais do seu ps2 */)
   println("Lucro:{calcularLucro(ps2)}")
 }
