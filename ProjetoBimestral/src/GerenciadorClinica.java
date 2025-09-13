import java.util.Scanner;

public class GerenciadorClinica {
    private static FilaDeAtendimento filaDeAtendimento;
    private static PilhaHistoricoAtendimento historico;
    private static Scanner scanner;

    public static void main(String[] args) {
        filaDeAtendimento = new FilaDeAtendimento();
        historico = new PilhaHistoricoAtendimento();
        scanner = new Scanner(System.in);

        System.out.println("=== SISTEMA DE GERENCIAMENTO DA CLÍNICA MÉDICA ===");

        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcaoValida();
            processarOpcao(opcao);
        }while (opcao != 5);

        System.out.println("Sistema encerrado.");
        scanner.close();
    }

    private static void exibirMenu(){
        System.out.println("\n===================================================");
        System.out.println("1. Adicionar novo paciente à fila");
        System.out.println("2. Atender próximo paciente");
        System.out.println("3. Exibir fila de atendimento");
        System.out.println("4. Exibir histórico de atendimentos");
        System.out.println("5. Sair");
        System.out.println("===================================================");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcaoValida(){
        while (!scanner.hasNextInt()){
            System.out.println("Entrada inválida");
            scanner.next();
        }

        int opcao = scanner.nextInt();
        scanner.nextLine();

        if (opcao < 1 || opcao > 5){
            System.out.println("Opção inválida! Digite um número entre 1 e 5: ");
            return lerOpcaoValida();
        }
        return opcao;
    }

    private static void processarOpcao(int opcao){
        if (opcao == 1){
            adicionarNovoPaciente();
        } else if (opcao == 2) {
            atenderProximoPaciente();
        } else if (opcao == 3) {
            filaDeAtendimento.mostrarFila();
        } else if (opcao == 4) {
            historico.mostrarHistorico();
        } else if (opcao == 5) {
            // sair
        }
    }

    private static void adicionarNovoPaciente(){
        System.out.println("Nome do paciente: ");
        String nome = scanner.nextLine().trim();

        if (nome.isEmpty()){
            System.out.println("Nome não pode estar vazio");
            return;
        }

        int idade = lerIdadevalida();

        System.out.println("Sintoma: ");
        String sintoma = scanner.nextLine().trim();

        if (sintoma.isEmpty()){
            System.out.println("Sintoma não pode estar vazio");
            return;
        }

        Paciente novoPaciente = new Paciente(nome, idade, sintoma);
        filaDeAtendimento.adicionarPaciente(novoPaciente);
    }

    private static int lerIdadevalida(){
        System.out.println("Idade do paciente: ");

        while (!scanner.hasNextInt()){
            System.out.println("Idade inválida. Digite um número inteiro");
            scanner.next();
        }

        int idade = scanner.nextInt();
        scanner.nextLine();

        if (idade <= 0 || idade > 120){
            System.out.println("Idade inválida. Idade deve estar entre 1 e 120 anos: ");
            return lerIdadevalida();
        }
        return idade;
    }

    private static void atenderProximoPaciente(){
        if (filaDeAtendimento.estaVazia()){
            System.out.println("Não há pacientes na fila para atender.");
            return;
        }

        Paciente pacienteAtendido = filaDeAtendimento.atenderPaciente();
        System.out.println("Atendendo paciente: ");
        System.out.println(pacienteAtendido.exibirInfo());

        historico.adicionarAoHistorico((pacienteAtendido));
        System.out.println("Atendimento concluído");
    }

}
