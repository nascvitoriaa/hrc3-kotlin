fun main() {
    var entre = 0
    var fora = 0
    var valor: Double

    println("Digite dez valores")

    for (intVar in 1..10) {
        print("Valor $intVar: ")
        valor = readLine()!!.toDouble()

        if (valor >= 24 && valor <= 42) {
            entre++
        } else {
            fora++
        }
    }

    println("Entre 24 e 42: $entre valores")
    println("Fora de 24 e 42: $fora valores")
}
