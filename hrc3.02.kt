fun main() {
    var v1: Int
    var v2: Int
    var soma: Int
    var quantidade: Int
    var intAtual: Int
    var media: Double

    println("Digite o primeiro número: ")
    v1 = readLine()!!.toInt()
    println("Digite o segundo número: ")
    v2 = readLine()!!.toInt()

    soma = 0
    quantidade = 0
    intAtual = v1

    if (v2 > intAtual) {
        while (intAtual <= v2) {
            soma = soma + intAtual
            quantidade = quantidade + 1
            intAtual = intAtual + 1
        }

        media = soma.toDouble() / quantidade
        println("A média dos números é igual a: $media")
    } else {
        println("Tente novamente! Não foi possível calcular.")
    }
}