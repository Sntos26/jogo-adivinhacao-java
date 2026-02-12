package org.example;

import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        boolean jogarNovamente = true;

        System.out.println("JOGO DE ADIVINHACAO");
        System.out.println("Adivinhe o numero entre 1 e 100");

        while (jogarNovamente) {

            //ESCOLHA DO NIVEL
            int nivel = 0;

            System.out.println("\nEscolha o nivel:");
            System.out.println("1 - Facil (10 tentativas)");
            System.out.println("2 - Medio (5 tentativas)");
            System.out.println("3 - Dificil (3 tentativas)");

            nivel = scanner.nextInt();

            while (nivel != 1 && nivel != 2 && nivel != 3) {
                System.out.println("Nivel invalido! Escolha 1, 2 ou 3.");
                nivel = scanner.nextInt();
            }

            int maxTentativas;

            if (nivel == 1) {
                maxTentativas = 10;
            } else if (nivel == 2) {
                maxTentativas = 5;
            } else {
                maxTentativas = 3;
            }

            //INICIO DO JOGO
            int numeroSecreto = random.nextInt(100) + 1;
            int tentativas = 0;
            boolean acertou = false;

            while (tentativas < maxTentativas) {

                System.out.println("\nTentativas restantes: " + (maxTentativas - tentativas));
                System.out.print("Digite seu palpite: ");
                int tentativa = scanner.nextInt();

                //VALIDACAO DO PALPITE
                while (tentativa < 1 || tentativa > 100) {
                    System.out.println("Numero invalido! Digite entre 1 e 100.");
                    tentativa = scanner.nextInt();
                }

                tentativas++;

                if (tentativa < numeroSecreto) {
                    System.out.println("O NUMERO E MAIOR");

                    if (nivel == 3) {
                        int diferenca = Math.abs(tentativa - numeroSecreto);
                        mostrarDica(diferenca);
                    }

                } else if (tentativa > numeroSecreto) {
                    System.out.println("O NUMERO E MENOR");

                    if (nivel == 3) {
                        int diferenca = Math.abs(tentativa - numeroSecreto);
                        mostrarDica(diferenca);
                    }

                } else {
                    acertou = true;
                    System.out.println("\nParabens! Voce acertou!");
                    System.out.println("Numero secreto: " + numeroSecreto);
                    System.out.println("Tentativas usadas: " + tentativas);
                    break;
                }
            }

            if (!acertou) {
                System.out.println("\nVoce perdeu!");
                System.out.println("O numero era: " + numeroSecreto);
            }

            System.out.print("\nQuer jogar novamente? (s/n): ");
            String resposta = scanner.next();

            if (resposta.equalsIgnoreCase("n")) {
                jogarNovamente = false;
            }
        }

        scanner.close();
        System.out.println("Obrigado por jogar!");
    }

    //METODO PARA DICA DO NIVEL DIFICIL
    public static void mostrarDica(int diferenca) {

        if (diferenca > 30) {
            System.out.println("Voce esta MUITO longe!");
        } else if (diferenca > 15) {
            System.out.println("Voce esta longe.");
        } else if (diferenca > 5) {
            System.out.println("Voce esta perto!");
        } else {
            System.out.println("Voce esta MUITO perto!");
        }
    }
}
