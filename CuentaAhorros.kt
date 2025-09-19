class CuentaAhorros(saldoInicial: Float, tasaAnual: Float) : Cuenta(saldoInicial, tasaAnual) {
    private var activa: Boolean = saldo >= 10000

    override fun consignar(cantidad: Float) {
        if (activa) {
            super.consignar(cantidad)
        } else {
            println("Cuenta inactiva, no se puede consignar.")
        }
    }

    override fun retirar(cantidad: Float) {
        if (activa) {
            if (cantidad <= saldo) {
                super.retirar(cantidad)
            } else {
                println("Fondos insuficientes para retirar.")
            }
        } else {
            println("Cuenta inactiva, no se puede retirar.")
        }
    }

    override fun extractoMensual() {
        if (numeroRetiros > 4) {
            comisionMensual += (numeroRetiros - 4) * 1000
        }
        super.extractoMensual()
        activa = saldo >= 10000
    }

    override fun imprimir() {
        println("=== Cuenta de Ahorros ===")
        super.imprimir()
        println("Cuenta activa: $activa")
        println("Total transacciones: ${numeroConsignaciones + numeroRetiros}")
    }
}
