package a3AlgoritmosEProgramacao;

public class FuncionarioProducao extends Funcionario {

	private int pecas;
	private double valorPeca;
	private double salarioFinal;
	
	public FuncionarioProducao(int matricula, String nome, int pecas, double valorPeca) {
		super(matricula, nome);
		this.pecas = pecas;
		this.valorPeca = valorPeca;
		
		
	} 
	
	public void calcularSalarioP(int pecas, double valorPeca) {
		this.pecas = pecas;
		this.valorPeca = valorPeca;
		
		salarioFinal = salarioBase + (pecas * valorPeca);
		
	}
	
	@Override
	public String toString() {
		return "-------------------------\n" + 
				 "\nFuncionário da Produção" +
				 "\n | Mátricula: " + matricula +
				 "\n | Nome: " + nome +
				 "\n | Pecas produzidas: " + pecas +
				 "\n | Valor por cada peça: " + valorPeca +
				 "\n | Salario Final: " + salarioFinal;
	}
	
}
