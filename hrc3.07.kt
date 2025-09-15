fun main() {
    var nota: Double
    var media: Double
    var soma = 0.0
    var contador = 1
    println("Digite as 6 notas")
    while (contador <= 6) {
        print("Nota $contador: ")
        nota = readLine()!!.toDouble()
        if (nota >= 0 && nota <= 10) {
            soma += nota
            contador++
        } else {
            println("Nota inválida! Digite um valor entre 0 e 10.")
        }
    }
    media = soma / 6
    println("\nSua média é: $media")
}