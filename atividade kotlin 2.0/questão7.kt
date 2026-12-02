fun verificarEmails(emails: List<String?>) {

    var contasInvalidas = 0

    for (email in emails) {

        if (email == null || (email?.length ?: 0) == 0) {
            contasInvalidas++
            println("Conta inválida: deletar")
        } else {
            println("Conta válida")
        }
    }

    println("Contas que precisam ser apagadas: $contasInvalidas")
}

fun main() {

    val listaEmails: List<String?> = listOf(
        "joao@gmail.com",
        null,
        "",
        "maria@hotmail.com",
        null,
        "pedro@gmail.com"
    )

    verificarEmails(listaEmails)
}