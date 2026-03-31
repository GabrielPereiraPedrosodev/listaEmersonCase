package pctExercicio1;

import java.util.Scanner;

public class Exercicio01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner receba = new Scanner(System.in);
		char option;
		double preco = 0;
		int quantidade;
		
		System.out.println("Menu Da Lanchonete");
		System.out.println("A- Café (R$4)");
		System.out.println("B- Suco (R$6)");
		System.out.println("C- Sanduiche (R$10)");
		System.out.println("Escolha A Opção");
		
		option = receba.next().charAt(0);
		System.out.println("Digite A Quantidade");
		quantidade = receba.nextInt();
		
		switch(option) {
		case 'A':
			preco = 4 * quantidade;
			break;
		case 'B':
			preco = 6 * quantidade;
			break;
		case 'C':
			preco = 10 * quantidade;
			break;
			default :
				System.out.println("Opção Invalida");	
		}
		System.out.println("Total Da Compra R$ " + preco);
		receba.close();
		
		
		
		
		

	}

}
