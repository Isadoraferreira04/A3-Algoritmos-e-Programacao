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
			opcao = sc.nextInt();
			
			switch(opcao) {
			case 1:
				
				System.out.print("Digite o numero de matricula do funcionário: ");
				int matricula = sc.nextInt();
				sc.nextLine();
				System.out.print("Digite o nome completo do funcionário: ");
				String nome = sc.nextLine();
				System.out.print("Se o funcionário recebe algo extra, informe o valor: ");
				double extra = sc.nextDouble();
				
				 FuncionarioBase funcionario = new FuncionarioBase(matricula, nome);
                 funcionarios.add(funcionario);
                 System.out.println("Funcionário padrão cadastrado!");
				break;
			
			case 2:
				break;
			case 3:
				break;
			case 4:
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

}
