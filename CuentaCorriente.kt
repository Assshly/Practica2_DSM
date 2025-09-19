class CuentaCorriente(saldoInicial: Float, tasaAnual: Float) : Cuenta(saldoInicial, tasaAnual) {
    private var sobregiro: Float = 0f

    override fun retirar(cantidad: Float) {
        if (cantidad <= saldo) {
            saldo -= cantidad
        } else {
            val exceso = cantidad - saldo
            saldo = 0f
            sobregiro += exceso
        }
        numeroRetiros++
    }

    override fun consignar(cantidad: Float) {
        if (sobregiro > 0) {
            if (cantidad >= sobregiro) {
                val restante = cantidad - sobregiro
                sobregiro = 0f
                saldo += restante
            } else {
                sobregiro -= cantidad
            }
        } else {
            super.consignar(cantidad)
        }
        numeroConsignaciones++
    }

    override fun imprimir() {
        println("=== Cuenta Corriente ===")
        super.imprimir()
        println("Total transacciones: ${numeroConsignaciones + numeroRetiros}")
        println("Sobregiro: $$sobregiro")
    }
}
