fun main() {
    var numero: Int
    var intVar: Int
    var conta: Int

    print("Digite até qual tabuada deseja ir? ")
    numero = readLine()!!.toInt()

    if (numero < 1) {
        println("O número deve ser maior ou igual a 1!")
    } else {
        println("\nTabuadas de 1 até $numero:\n")

        for (intVar in 1..numero) {
            println("Tabuada do $intVar:")

            for (conta in 1..10) {
                println("$intVar x $conta = ${intVar * conta}")
            }

            println()
        }
    }
}
