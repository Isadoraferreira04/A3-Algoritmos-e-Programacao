package a3AlgoritmosEProgramacao;

public class FuncionarioBase extends Funcionario {
	
	private double extra;
	private double salarioFinal;
	
	public FuncionarioBase(int matricula, String nome, double extra) {
		super(matricula, nome);
		this.extra = 0;
		this.salarioFinal = salarioBase + extra;
		
	}
	 
	@Override
	public String toString() {
		return "-------------------------\n" + 
				 "\n Funcionario Padrão" +
				 "\n | Mátricula: " + matricula +
				 "\n | Nome: " + nome +
				 "\n | Extras: " + extra +
				 "\n | Salário final: " + salarioFinal;
	}
	
	
}
