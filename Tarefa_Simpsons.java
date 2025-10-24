import java.util.LinkedList;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Tarefa_Simpsons {
    private static LinkedList<String> listaSimpsons = new LinkedList<>();
    
    private static Scanner scanner = new Scanner(System.in);
        public static void main(String[] args) {
        int opcao = 0;
        while (opcao != 10) {
            exibirMenu();
            try {
                opcao = scanner.nextInt();
                scanner.nextLine();
                switch (opcao) {
                    case 1:
                        adicionarNoFim();
                        break;
                    case 2:
                        adicionarNoInicio();
                        break;
                    case 3:
                        adicionarPorPosicao();
                        break;
                    case 4:
                        removerDoInicio();
                        break;
                    case 5:
                        removerDoFim();
                        break;
                    case 6:
                        removerPorPosicao();
                        break;
                    case 7:
                        verificarNome();
                        break;
                    case 8:
                        imprimirLista();
                        break;
                    case 9:
                        esvaziarLista();
                        break;
                    case 10:
                        System.out.println("Encerrando o teste dos Simpsons. Tchau!");
                        break;
                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Por favor, digite um número.");
                scanner.nextLine();
                opcao = 0;
            }
        }
        scanner.close();
    }
    private static void exibirMenu() {
        System.out.println("\n--- Teste Interativo (Listas Duplamente Encadeadas) ---");
        System.out.println("1. Adicionar nome (no FIM)");
        System.out.println("2. Adicionar nome (no INÍCIO)");
        System.out.println("3. Adicionar nome (em Posição Específica)");
        System.out.println("4. Remover nome (do INÍCIO)");
        System.out.println("5. Remover nome (do FIM)");
        System.out.println("6. Remover nome (de Posição Específica)");
        System.out.println("7. Verificar se nome existe na lista");
        System.out.println("8. Imprimir lista e tamanho");
        System.out.println("9. Esvaziar a lista");
        System.out.println("10. Sair");
        System.out.print("Escolha uma opção: ");
    }
    private static void adicionarNoFim() {
        System.out.print("Digite o nome para adicionar no FIM: ");
        String nome = scanner.nextLine();
        listaSimpsons.addLast(nome);
        System.out.println("'" + nome + "' foi adicionado ao final.");
        imprimirLista();
    }
    private static void adicionarNoInicio() {
        System.out.print("Digite o nome para adicionar no INÍCIO: ");
        String nome = scanner.nextLine();
        listaSimpsons.addFirst(nome);
        System.out.println("'" + nome + "' foi adicionado no início.");
        imprimirLista();
    }
    private static void adicionarPorPosicao() {
        try {
            System.out.print("Digite o nome: ");
            String nome = scanner.nextLine();
            System.out.print("Digite a Posição (índice) onde quer inserir: ");
            int pos = scanner.nextInt();
            scanner.nextLine();
            if (pos < 0 || pos > listaSimpsons.size()) {
                System.out.println("Posição inválida. (Deve ser entre 0 e " + listaSimpsons.size() + ")");
            } else {
                listaSimpsons.add(pos, nome);
                System.out.println("'" + nome + "' foi adicionado na posição " + pos + ".");
                imprimirLista();
            }
        } catch (InputMismatchException e) {
            System.out.println("Erro: Posição inválida. Digite um número.");
            scanner.nextLine();
        }
    }
    private static void removerDoInicio() {
        if (listaSimpsons.isEmpty()) {
            System.out.println("A lista já está vazia.");
            return;
        }
        String removido = listaSimpsons.removeFirst();
        System.out.println("Removido do INÍCIO: '" + removido + "'");
        imprimirLista();
    }
    private static void removerDoFim() {
        if (listaSimpsons.isEmpty()) {
            System.out.println("A lista já está vazia.");
            return;
        }
        String removido = listaSimpsons.removeLast();
        System.out.println("Removido do FIM: '" + removido + "'");
        imprimirLista();
    }
    private static void removerPorPosicao() {
        if (listaSimpsons.isEmpty()) {
            System.out.println("A lista já está vazia. Nada para remover.");
            return;
        }
        try {
            System.out.print("Digite a Posição (índice) que quer remover: ");
            int pos = scanner.nextInt();
            scanner.nextLine(); // Limpa buffer
            String removido = listaSimpsons.remove(pos); // Lança exceção se pos for inválida
            System.out.println("Removido da Posição " + pos + ": '" + removido + "'");
            imprimirLista();
        } catch (InputMismatchException e) {
            System.out.println("Erro: Posição inválida. Digite um número.");
            scanner.nextLine(); // Limpa buffer
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Erro: Posição não existe na lista.");
        }
    }
    private static void verificarNome() {
        System.out.print("Digite o nome que deseja verificar: ");
        String nome = scanner.nextLine();
        boolean contem = listaSimpsons.contains(nome);
        if (contem) {
            System.out.println("Resultado: SIM, '" + nome + "' está na lista.");
        } else {
            System.out.println("Resultado: NÃO, '" + nome + "' não está na lista.");
        }
    }
    private static void imprimirLista() {
        System.out.println("\n--- LISTA ATUAL ---");
        if (listaSimpsons.isEmpty()) {
            System.out.println("[A lista está vazIA]");
        } else {
            System.out.println(listaSimpsons);
        }
        System.out.println("Tamanho atual: " + listaSimpsons.size());
        System.out.println("-------------------");
    }
    private static void esvaziarLista() {
        listaSimpsons.clear();
        System.out.println("A lista foi esvaziada.");
        imprimirLista();
    }
}