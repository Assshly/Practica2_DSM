fun main() {
    println("=== BANCO INTERACTIVO ===")
    println("Seleccione tipo de cuenta:")
    println("1. Cuenta de Ahorros")
    println("2. Cuenta Corriente")
    print("Opción: ")

    val tipo = readLine()?.toIntOrNull()

    print("Ingrese saldo inicial: ")
    val saldo = readLine()?.toFloatOrNull() ?: 0f

    print("Ingrese tasa anual (%): ")
    val tasa = readLine()?.toFloatOrNull() ?: 0f

    val cuenta: Cuenta = when (tipo) {
        1 -> CuentaAhorros(saldo, tasa)
        2 -> CuentaCorriente(saldo, tasa)
        else -> {
            println("Opción inválida.")
            return
        }
    }

    while (true) {
        println("\n--- MENÚ DE OPERACIONES ---")
        println("1. Consignar")
        println("2. Retirar")
        println("3. Calcular interés mensual")
        println("4. Generar extracto mensual")
        println("5. Mostrar información")
        println("0. Salir")
        print("Opción: ")

        when (readLine()?.toIntOrNull()) {
            1 -> {
                print("Monto a consignar: ")
                val monto = readLine()?.toFloatOrNull() ?: 0f
                cuenta.consignar(monto)
            }
            2 -> {
                print("Monto a retirar: ")
                val monto = readLine()?.toFloatOrNull() ?: 0f
                cuenta.retirar(monto)
            }
            3 -> cuenta.calcularInteresMensual()
            4 -> cuenta.extractoMensual()
            5 -> cuenta.imprimir()
            0 -> {
                println("Gracias por usar el banco.")
                break
            }
            else -> println("Opción inválida.")
        }
    }
}
