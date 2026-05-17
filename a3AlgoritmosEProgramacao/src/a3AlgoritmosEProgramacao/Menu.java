package a3AlgoritmosEProgramacao;
import java.util.Scanner;
import java.util.ArrayList;
public class Menu {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		ArrayList<Funcionario> funcionarios = new ArrayList<>();
		int opcao = 5;
		
		do {
			
			System.out.println("\n--------- Menu Folha de Pagamentos ---------");
			System.out.println("       Escolha uma opção!");
			System.out.println("   1 - Cadastrar Funcionário Padrão");
			System.out.println("   2 - Cadastrar Funcionário comissionado");
			System.out.println("   3 - Cadastrar Funcionário Produção");
			System.out.println("   4 - Gerar Folha de Pagamento");
			System.out.println("   0 - Sair do Programa");
			System.out.println("--------------------------------------------");
			System.out.print("       Digite aqui sua Opção: ");
			opcao = sc.nextInt();
			
			switch(opcao) {
			case 1:
				
				int matricula = lerIntPositivo(sc, "Digite o numero de matricula do funcionário: ");
			    sc.nextLine();
			    
			    String nome = lerNome(sc, "Digite o nome completo do funcionário: ");
			    
			    double extra = lerDoublePositivo(sc, "Se o funcionário recebe algo extra, informe o valor: ");
			    
				 FuncionarioBase funcionarioBase = new FuncionarioBase(matricula, nome, extra);
				 
                 funcionarios.add(funcionarioBase);
                 
                 System.out.println("Funcionário padrão cadastrado!");
                 
                 break;
			
			case 2:
				
				matricula = lerIntPositivo(sc, "Digite o numero de matricula do funcionário: ");
			    sc.nextLine();
				
			    nome = lerNome(sc, "Digite o nome completo do funcionário: ");
				
			    double vendas = lerDoublePositivo(sc, "Valor vendido pelo funcionário: ");
				
				FuncionarioComissionado funcionarioComissionado = new FuncionarioComissionado(matricula, nome);
				
				funcionarioComissionado.calcularSalarioC(vendas);
				
				funcionarios.add(funcionarioComissionado);
				
				System.out.println("Funcionário Comissionado cadastrado!");
				
				break;
				
			case 3:
				
				matricula = lerIntPositivo(sc, "Digite o número de matricula do funcionário: ");
			    sc.nextLine();
				
			    nome = lerNome(sc, "Digite o nome completo do funcionário: ");
				
			    int pecas = lerIntPositivo(sc, "Informe a quantidade de peças produzidas: ");
				
			    double valorPeca = lerDoublePositivo(sc, "Informe o valor recebido por peça: ");
				
				FuncionarioProducao funcionarioProducao = new FuncionarioProducao(matricula, nome, pecas, valorPeca);
				
				funcionarioProducao.calcularSalarioP(pecas, valorPeca);
				
				funcionarios.add(funcionarioProducao);
				
				System.out.println("Funcionário Comissionado cadastrado!");
				
				break;
				
			case 4:
				
				for(Funcionario f: funcionarios) {
					System.out.println(f);
				}
				
				break;
				
			case 0:
				
				System.out.println("\nO programa será finalizado....");
				
				break;
				
			default:
				System.out.println("\nA opção digitada é inválida, tente novamente");
				
			}
			
			
		}while (opcao != 0);
		
		System.out.println("O programa foi finalizado, volte sempre!");

	}
	
	public static int lerIntPositivo(Scanner sc, String mensagem) {
	    int valor;

	    while (true) {
	        System.out.print(mensagem);

	        if (sc.hasNextInt()) {
	            valor = sc.nextInt();

	            if (valor >= 0) {
	                return valor;
	            } else {
	                System.out.println("O valor não pode ser negativo!");
	            }

	        } else {
	            System.out.println("Digite apenas números inteiros!");
	            sc.next();
	        }
	    }
	}

	public static double lerDoublePositivo(Scanner sc, String mensagem) {
	    double valor;

	    while (true) {
	        System.out.print(mensagem);

	        if (sc.hasNextDouble()) {
	            valor = sc.nextDouble();

	            if (valor >= 0) {
	                return valor;
	            } else {
	                System.out.println("O valor não pode ser negativo!");
	            }

	        } else {
	            System.out.println("Digite apenas números!");
	            sc.next();
	        }
	    }
	}

	public static String lerNome(Scanner sc, String mensagem) {
	    String nome;

	    while (true) {
	        System.out.print(mensagem);

	        nome = sc.nextLine();
 
	        if (nome.matches(".*[a-zA-ZÀ-ÿ].*")) {
	            return nome;
	        } else {
	            System.out.println("Digite um nome válido!");
	        }
	    }
	}

}
