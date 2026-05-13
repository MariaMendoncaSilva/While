package whileExemplo;

import java.util.Random;
import java.util.Scanner;

public class cavernaDragao {


	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		Random gerar = new Random();

		int pontos = 0;
		int statusJogo = 1;
		System.out.println("Cuidado, tem dragões ");
		while (statusJogo == 1) {
			System.out.println("Escolha seu caminho: 1 Frente | 2 Esquerda | 3 Direita");
			int escolher = ler.nextInt();
			int evento = gerar.nextInt(3);
			if (evento == 0) {
				System.out.println("O dragão apareceu e você foi atingido.");
				statusJogo = 0;
			} else if (evento == 1) {
				int moedas = gerar.nextInt(100) + 1;
				pontos += moedas;
				System.out.println("você achou um baú, receba seu prêmio... " + moedas + " moedas!");
				System.out.println("Total de pontos: " + pontos);
				if (pontos >= 200) {
					System.out.println("boa, você consegiu a pontuação para escapar");
					statusJogo = 0;
				} else {

					System.out.println("O corredor ta vazio, anda devagar");
				}
				System.out.println("pontuação: " + pontos);
				System.out.println("Obrigado por jogar");
			}
		}
		ler.close();
	}
}
