package testepeloamor;
import java.util.Scanner;

public class sistema_de_cadastro {
    
    static String[] nome = new String[100];
    static String[] cpf = new String[100];
    static String[] email = new String[100];
    static String[] senha = new String[100];
    static int totalClientes = 0;
    static Scanner leia = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        while(true) {
            System.out.println("========= SISTEMA DE CADASTRO ======");
            System.out.println("1 - CADASTRAR CLIENTE");
            System.out.println("2 - LISTAR CLIENTES");
            System.out.println("3 - BUSCAR CLIENTE");
            System.out.println("4 - REMOVER CLIENTE");
            System.out.println("5 - SAIR");
            System.out.println(" ====================================");
            System.out.println(" ");
            System.out.print("Escolha uma opção: ");
            int opcao = leia.nextInt();
            
            switch (opcao) {
                case 1:
                    cadastro();
                    break;
                case 2:
                    lista();
                    break;
                case 3:
                    buscar();
                    break;
                case 4:
                    remover();
                    break;
                case 5:
                    System.out.println("Saindo..");
                    System.exit(0);
                    break;
                default:
                    System.out.println("");
                    System.out.println("Opção inválida!");
                    System.out.println("");
                    break;
            }
        }
    }
    
    public static void cadastro() {
        System.out.print("Digite seu nome: ");
        String nomeCliente = leia.next();

        System.out.print("Digite seu CPF: ");
        String cpfCliente = leia.next();
        
        System.out.print("Digite seu Email: ");
        String emailCliente = leia.next();
        
        System.out.print("Digite sua senha: ");
        String senhaCliente = leia.next();
        
        System.out.print("Confirme sua senha: ");
        String confirmacao = leia.next();
        
        if (senhaCliente.equals(confirmacao)) {
            nome[totalClientes] = nomeCliente;
            cpf[totalClientes] = cpfCliente;
            email[totalClientes] = emailCliente;
            senha[totalClientes] = senhaCliente;
            totalClientes++;
            System.out.println(" Cliente cadastrado com sucesso!\n");
        } else {
            System.out.println(" As senhas não conferem!\n");
        }
    }
    
    public static void lista() {
        System.out.println("Listando clientes...\n");
        if (totalClientes>0) {
            System.out.println("========== CLIENTES CADASTRADOS =========");
            for (int i=0; i < totalClientes; i++) {
                System.out.println("Cliente "+ (i+1) +":");
                System.out.println("Nome:"+ nome[i]);
                System.out.println("CPF:"+ cpf[i]);
                System.out.println("Email:"+ email[i]);
                System.out.println("");
            }
            System.out.println("Total: "+ totalClientes +" Clientes");
            System.out.println("=====================================");
        }else{
            System.out.println("Nenhum cliente cadastrado!\n");
        }
    }
    
    public static void buscar() {
    System.out.println("Buscando cliente...\n");
    System.out.println("========================");
    System.out.print("Digite o nome, CPF ou email: ");
    String busca = leia.next();

    boolean encontrou = false;
    
    for (int i = 0; i < totalClientes; i++) {
        if (nome[i].equals(busca) || cpf[i].equals(busca) || email[i].equals(busca)) {
            encontrou = true;
            System.out.println("\n Cliente encontrado!");
            System.out.println("Nome: " + nome[i]);
            System.out.println("CPF: " + cpf[i]);
            System.out.println("Email: " + email[i]);
            System.out.println("========================\n");
            break;
        }
    }
    
    if (!encontrou) {
        System.out.println(" Cliente não encontrado!\n");
    }
}
    
    
    public static void remover() {
        System.out.println("Removendo cliente...\n");
    }
    
}