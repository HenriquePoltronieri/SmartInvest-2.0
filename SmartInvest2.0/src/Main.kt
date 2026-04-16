import java.time.LocalDate
import java.time.temporal.ChronoUnit
import kotlin.random.Random

abstract class Investimento(val titular: String) {

    // Encapsulamento
    protected var saldo: Double = 0.0
    protected val dataAbertura: LocalDate = LocalDate.now().minusDays(100)

    // Controle de lucro acumulado
    protected var lucro: Double = 0.0

    protected abstract fun calcularRendimento()

    fun aplicar(valor: Double) {
        if (valor > 0) {
            saldo += valor
            println("Aplicação de R$$valor realizada.")
        }
    }

    fun atualizarRendimento() {
        calcularRendimento()
    }

    fun resgatar(valor: Double) {
        if (valor <= 0) {
            println("Valor inválido para resgate.")
            return
        }

        val dias = ChronoUnit.DAYS.between(dataAbertura, LocalDate.now())

        val taxa = if (dias < 90) 0.225 else 0.15

        // imposto apenas sobre o lucro proporcional ao valor resgatado
        val proporcao = valor / saldo
        val lucroProporcional = lucro * proporcao
        val imposto = lucroProporcional * taxa

        val valorTotal = valor + imposto

        if (valorTotal > saldo) {
            println("Saldo insuficiente após impostos.")
            return
        }

        saldo -= valorTotal
        lucro -= lucroProporcional

        println("Resgate de R$$valor realizado.")
        println("Imposto pago: R$$imposto")
    }

    fun consultarSaldo() {
        println("Titular: $titular | Saldo: R$$saldo | Lucro: R$$lucro")
    }
}

class FundoImobiliario(titular: String) : Investimento(titular) {

    override fun calcularRendimento() {
        val rendimento = saldo * 0.005 // 0.5%
        saldo += rendimento
        lucro += rendimento
        println("Rendimento FI aplicado: R$$rendimento")
    }
}

class CriptoAtivo(titular: String) : Investimento(titular) {

    override fun calcularRendimento() {
        val taxa = Random.nextDouble(-0.05, 0.10)
        val rendimento = saldo * taxa

        saldo += rendimento
        lucro += rendimento

        println("Rendimento Cripto: ${"%.2f".format(taxa * 100)}% | Valor: R$$rendimento")
    }
}

fun main() {

    val fi = FundoImobiliario("Carlos")
    val cripto = CriptoAtivo("Ana")

    println("aplicando")
    fi.aplicar(1000.0)
    cripto.aplicar(1000.0)

    println("\nRendimentos")
    repeat(3) {
        fi.atualizarRendimento()
        cripto.atualizarRendimento()
    }

    println("\nSaldo")
    fi.consultarSaldo()
    cripto.consultarSaldo()

    println("\nREsgates")
    fi.resgatar(500.0)
    cripto.resgatar(500.0)

    println("\nSaldo final")
    fi.consultarSaldo()
    cripto.consultarSaldo()
}
