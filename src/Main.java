import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Carro carro = null;
       int opcao = 0;
       while (opcao != 5) {
           System.out.println("\n==== CarTraker ====");
           System.out.println("1 - Cadastrar Carro");
           System.out.println("2 - Registrar Rolê");
           System.out.println("3 - Agendar Serviço");
           System.out.println("4 - Exibir Status");
           System.out.println("5 - Sair");
           opcao = scanner.nextInt();
           switch (opcao) {
               case 1:
                   System.out.print("Modelo: ");
                   String modelo = scanner.next();
                   System.out.print("Ano: ");
                   int ano = scanner.nextInt();
                   System.out.print("KM inicial: ");
                   double km = scanner.nextDouble();
                   carro = new Carro(modelo, ano, km);
                   System.out.println("Carro cadastrado!");

                   break;

               case 2:
                   System.out.print("KM percorridos: ");
                   double kmPercorridos = scanner.nextDouble();
                   carro.registrarRole(kmPercorridos);
                   System.out.println("Rolê registrado!");

                   break;

               case 3:
                   System.out.print("Serviço: ");
                   String servico = scanner.next();
                   carro.agendarServico(servico);
                   System.out.println("Serviço agendado!");

                   break;


               case 4:
                   carro.exibirStatus();

                   break;

               case 5:
                   System.out.println("Até mais...");

               default:
                   System.out.println("Opção inválida!");
           }
           }
       }
    }

