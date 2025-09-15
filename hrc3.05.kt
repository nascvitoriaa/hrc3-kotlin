fun main() {
    var v1: Int
    var v2: Int
    var soma = 0
    var quantidade = 0
    var intVar: Int
    var media: Double
    print("Digite o primeiro número: ")
    v1 = readLine()!!.toInt()
    print("Digite o segundo número: ")
    v2 = readLine()!!.toInt()
    intVar = v1
    if (v2 > intVar) {
        while (intVar <= v2) {
            soma += intVar
            quantidade += 1
            intVar += 1
        }
        media = soma.toDouble() / quantidade
        println("A média dos números é igual a: $media")
    } else {
        println("Tente novamente!")
    }
}