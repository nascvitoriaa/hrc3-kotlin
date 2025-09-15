fun main() {
    var numero: Int
    var intVar: Int

    print("Digite um número: ")
    numero = readLine()!!.toInt()

    if (numero <= 0) {
        println("Tente novamente!")
    } else {
        println("Números de 1 á $numero")

        for (intVar in 1..numero) {
            println(intVar)
        }
    }
}
