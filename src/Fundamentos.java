// ✅ if/else
// ✅ for
// ✅ while (através do do/while)
// ✅ Strings
// ✅ Métodos
// ✅ ArrayList
// ✅ Scanner
// ✅ switch
// ✅ try/catch

import java.util.ArrayList;
import java.util.Scanner;

public class Fundamentos {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> notas = new ArrayList<>();
         int numero;

        do {
            System.out.println("Menu de opcoes");
            System.out.println("1 - Adicionar nota");
            System.out.println("2 - Mostrar notas");
            System.out.println("3 - Calcular média");
            System.out.println("4 - Mostrar maior nota");
            System.out.println("5 - Mostrar menor nota");
            System.out.println("6 - Contar aprovados");
            System.out.println("7 - Contar reprovados");
            System.out.println("8 - Sair");

            numero = scanner.nextInt();
            scanner.nextLine();

            switch (numero) {
                case 1:
                    System.out.println("Digite as notas separadas por espaco (ex: 10 24 58) ou 'sair':");
                    String entrada = scanner.nextLine().trim();

                    if (!entrada.equalsIgnoreCase("sair")) {
                        String[] pedacos = entrada.split(" ");

                        for (String pedaco : pedacos) {
                            if (pedaco.isEmpty()) {
                                continue;
                            }

                            try {
                                int nota = Integer.parseInt(pedaco);
                                notas.add(nota);
                                System.out.println("Nota " + nota + " adicionada!");
                            } catch (NumberFormatException e) {
                                System.out.println("Erro: '" + pedaco + "' nao e um numero valido.");
                            }
                        }
                    } else {
                        System.out.println("Operação cancelada.");
                    }
                    break;
                case 2:
                    mostrarNotas(notas);
                    break;
                case 3:
                    System.out.println("Media: " + calcularMedia(notas));
                    break;
                case 4:
                    System.out.println("Maior nota : " + maiorNota(notas));
                    break;
                case 5:
                    System.out.println("Menor nota : " + menorNota(notas));
                    break;
                case 6:
                    contarAprovados(notas);
                    break;
                case 7:
                    contarReprovados(notas);
                    break;
                case 8:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
                    break;
            }
        } while (numero != 8);

        scanner.close();
    }

    public static void mostrarNotas(ArrayList<Integer> notas) {
        if (notas.isEmpty()){
            System.out.println("Nenhuma nota cadastrada ainda");
            return;
        }
        System.out.println("Notas cadastradas:");
        for (Integer nota : notas) {
            System.out.println("- " + nota);
        }
    }

    public static double calcularMedia(ArrayList<Integer> notas) {
        if (notas.isEmpty()) {
            return 0.0;
        }
        int soma = 0;
        for (int nota : notas) {
            soma += nota;
        }
        return (double) soma / notas.size();
    }

    public static int maiorNota(ArrayList<Integer> notas) {
        if (notas.isEmpty()) {
            System.out.println("Nenhuma nota cadastrada.");
            return 0;
        }
        int maior = notas.get(0);
        for (Integer nota : notas) {
            if (nota > maior) {
                maior = nota;
            }
        }
        return maior;
    }

    public static int menorNota(ArrayList<Integer> notas) {
        if (notas.isEmpty()) {
            System.out.println("Nenhuma nota cadastrada.");
            return 0;
        }
        int menor = notas.get(0);
        for (Integer nota : notas) {
            if (nota < menor) {
                menor = nota;
            }
        }
        return menor;
    }

    public static void contarAprovados (ArrayList<Integer> notas){
        if (notas.isEmpty()) {
            System.out.println("Nenhuma nota para avaliar.");
            return;
        }
        int contadorAprovados = 0;
        for (Integer nota : notas) {
            if (nota >= 60) {
                contadorAprovados++;
            }
        }
        System.out.println("Total de alunos aprovados: " + contadorAprovados);
    }
    public static void contarReprovados (ArrayList<Integer> notas){
        if (notas.isEmpty()) {
            System.out.println("Nenhuma nota para avaliar.");
            return;
        }
        int contadorReprovados = 0;
        for (Integer nota : notas) {
            if (nota < 60) {
                contadorReprovados++;
            }
        }
        System.out.println("Total de alunos reprovados: " + contadorReprovados);
    }
}

