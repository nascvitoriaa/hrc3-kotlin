fun main() {
    var nota1: Double
    var nota2: Double
    var media: Double
    var aprovados = 0
    var resposta: String

    do {
        print("Digite a primeira nota: ")
        nota1 = readLine()!!.toDouble()

        print("Digite a segunda nota: ")
        nota2 = readLine()!!.toDouble()

        media = (nota1 + nota2) / 2
        println("Média final: $media")

        if (media >= 9.5) {
            println("PARABÉNS! Aluno aprovado!")
            aprovados++
        } else {
            println("INFELIZMENTE! Aluno reprovado.")
        }

        print("Deseja calcular a média de outro aluno Sim/Não? ")
        resposta = readLine()!!

    } while (resposta.equals("S", ignoreCase = true))

    println("\nAlunos aprovados: $aprovados")
}
