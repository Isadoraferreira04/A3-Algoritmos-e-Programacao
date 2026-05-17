package a3AlgoritmosEProgramacao;

public class FuncionarioComissionado extends Funcionario {
	
	private double vendas;
	private double salarioFinal;
	
	public FuncionarioComissionado(int matricula, String nome) {
		super(matricula, nome);
	}
	
	//metódo para calcular o salário desse funcionário
	public void calcularSalarioC(double vendas) {
		this.vendas = vendas;
		
		salarioFinal = salarioBase + (vendas * 0.10);
	} 

	@Override
	public String toString() {
		return "-------------------------\n" + 
				 "\nFuncionário Comissionado" +
				 "\n | Mátricula: " + matricula +
				 "\n | Nome: " + nome +			
				 "\n | Total de vendas: " + vendas +
				 "\n | Salário: " + salarioFinal;
	}
}
