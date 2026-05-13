package whileExemplo;
import java.util.Random;
import java.util.Scanner;
public class desafioUm {
	public static void main(String[] args) {
		
	
		        Scanner ler = new Scanner(System.in);
		        Random gerador = new Random();
		        
		        int numeroAle = gerador.nextInt(100) + 1; 
		        int tentativa = 0;
		        int chute = 0;
		        while (chute != numeroAle) {
		        	System.out.println(" Escolha um número de 1 a 100: ");
		            System.out.print("Digite seu chute: ");
		            chute = ler.nextInt();
		            tentativa++;
		   if (chute < numeroAle) {
		                System.out.println("Tente um número maior");
		            } else if (chute > numeroAle) {
		                System.out.println("Tente um número menor");
		            } else {
		                System.out.println(" Você acertou");
		                System.out.println("O número secreto era: " + numeroAle);
		                System.out.println("Total de tentativas: " + tentativa);
		                ler.close();
		            }
		  
		        
		        }
	}
}

		
