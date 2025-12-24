import java.util.Scanner;

public class Vector {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("=============");
            System.out.println("Desafio Vetores!");
            System.out.println("=============");
            System.out.println("1- Ordenar + Vogais");
            System.out.println("2- Par/Impar");
            System.out.println("3- Nome Invertido");
            System.out.println("0- Sair");
            System.out.println("Escolha uma das opções: ");

            opcao = sc.nextInt();
            sc.nextLine();

            System.out.println();

            switch (opcao) {
                case 1:
                    System.out.println(">> Exercicio 1 selecionado!");

                    System.out.println("Quantos numeros quer informar? ");

                    int n = sc.nextInt();

                    int[] vetor = new int[n];

                    for (int i = 0; i < vetor.length; i++){
                    System.out.println("Digite um numero " + (i + 1) + " ");
                        System.out.println("Preenchendo posição: " + i);
                    vetor[i] = sc.nextInt();
                    }


                    for (int i = 0; i < vetor.length - 1; i++){
                        for (int j = 0; j < vetor.length -1; j++){
                            if (vetor[j] > vetor[j + 1]){
                                int temp = vetor[j];
                                vetor[j] = vetor[j + 1];
                                vetor[j + 1] = temp;
                            }
                        }
                    }
                    System.out.println("Vetor ordenado: ");
                    for (int i = 0; i < vetor.length; i++){
                        System.out.println(vetor[i] + " ");
                    }
                    System.out.println();


                    sc.nextLine();
                    System.out.println("Digite um nome: ");
                    String nome = sc.nextLine();

                    char[] letras = nome.toLowerCase().toCharArray();

                    int contVogais = 0;

                    for (int i = 0; i < letras.length; i++){
                        if (letras[i] == 'a' || letras[i] == 'e' || letras[i] == 'i' || letras[i] == 'o' || letras[i] == 'u'){

                            contVogais++;
                        }
                    }
                    System.out.println("Quantidade de vogais digitadas no nome: " + contVogais);

                    break;

                case 2:
                    System.out.println(">> Exercicio 2 selecionado!");

                    System.out.println("Quantos numero deseja informar? ");
                    int n2 = sc.nextInt();

                    int [] vetor2 = new int[n2];

                    for (int i = 0; i < vetor2.length; i++){
                        System.out.println("Digite o numero " + (i + 1) + ": ");
                        vetor2[i] = sc.nextInt();
                    }

                    for (int i = 0; i < vetor2.length; i++){
                        if (vetor2[i] % 2 == 0){
                            vetor2[i] = vetor2[i] * 2;
                        }else {
                            vetor2[i] = (int) Math.pow(vetor2[i] , 2);
                        }
                    }
                    System.out.println("Vetor resultante: ");
                    for (int i = 0; i < vetor2.length; i++){
                        System.out.print(vetor2[i] + " ");
                    }
                    System.out.println();
                    break;


                case 3:
                    System.out.println(">> Exercicio 3 selecionado!");

                    System.out.println("Digite um nome: ");
                    String name = sc.nextLine();

                    char[] letra= name.toCharArray();

                    String invertido = "";

                    for (int i = letra.length - 1 ; i >= 0; i--){
                        invertido += letra[i];
                    }
                    System.out.println("Nome invertido: " + invertido);
                    break;



                case 0:
                    System.out.println("Encerrando o programa...");
                    break;


                default:
                    System.out.println("Opção inválida! Tente novamente...");
            }

            System.out.println();


        }while(opcao != 0);
        sc.close();

    }
}
