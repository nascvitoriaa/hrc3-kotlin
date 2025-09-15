fun main() {
    var soma: Int
    var numero: Int
    var quantidade: Int
    var media: Double

    soma = 0
    quantidade = 0

    for (numero in 15..100) {
        soma = soma + numero
        quantidade = quantidade + 1
    }

    media = soma.toDouble() / quantidade

    println("A média dos números entre 15 e 100 é: $media")
}