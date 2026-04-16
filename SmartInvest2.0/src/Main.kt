import java.time.LocalDate
import java.time.temporal.ChronoUnit

/**
 * EXERCÍCIO 4: FINTECH SMARTINVEST
 * * Pilares a aplicar:
 * - Abstração: Investimento.
 * - Encapsulamento: Saldo e data protegidos.
 * - Herança: Tipos de ativos financeiros.
 * - Polimorfismo: Cálculo de rendimento e tributação.
 */

abstract class Investimento(val titular: String) {
    // TODO: Encapsulamento - Campos privados
    protected var saldo: Double = 0.0
    protected val dataAbertura: LocalDate = LocalDate.now().minusDays(100) // Simulação

    abstract fun calcularRendimento()

    fun aplicar(valor: Double) {
        if (valor > 0) saldo += valor
    }

    fun resgatar(valor: Double) {
        val dias = ChronoUnit.DAYS.between(dataAbertura, LocalDate.now())
        // TODO: Lógica Adicional - Tributação Regressiva
        // Se dias < 90, taxa 22.5% sobre o lucro. Se não, 15%.
        // TODO: Validar se saldo é suficiente após impostos
    }

    fun consultarSaldo() = println("Titular: $titular | Saldo Atual: R$$saldo")
}

class FundoImobiliario(titular: String) : Investimento(titular) {
    override fun calcularRendimento() {
        // TODO: Polimorfismo - Rendimento fixo mensal (ex: 0.5%)
        return
    }
}

class CriptoAtivo(titular: String) : Investimento(titular) {
    override fun calcularRendimento() {
        // TODO: Polimorfismo - Rendimento volátil (Random entre -5% e +10%)
            }
}

fun main() {
    // TODO: Realizar aplicações, esperar rendimentos e testar resgates com impostos
}