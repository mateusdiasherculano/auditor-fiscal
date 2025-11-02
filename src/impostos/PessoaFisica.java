package impostos;

public class PessoaFisica extends Pessoa {

    public final double RECEITA_ANUAL_ISENCAO = 50000;
    public final double ALIQUOTA_IMPOSTO_RENDA = 0.20;

    private final double receitaAnual;

    public PessoaFisica(String nome, double receitaAnual) {
        super(nome);
        this.receitaAnual = receitaAnual;
    }

    public double getReceitaAnual() {
        return receitaAnual;
    }

    @Override
    public double calcularImpostos() {
        double valorImpostos = 0;

        if (getReceitaAnual() > RECEITA_ANUAL_ISENCAO) {
            valorImpostos = getReceitaAnual() * ALIQUOTA_IMPOSTO_RENDA;
        }

        return valorImpostos;
    }

}
