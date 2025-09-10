package POO.modificadores;

import java.util.Scanner;

public class ObjetoPessoaAutomovel {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		Pessoa pessoa = new Pessoa();
		String cor, nome;
		int velocidade;
		System.out.println("Informe a cor do carro");
		cor = ler.next();
		System.out.println("Informe o nome do carro");
		nome = ler.next();
		System.out.println("Informe a velocidade do carro");
		velocidade = ler.nextInt();
		System.out.println("O carro comprado foi " + nome + " a cor do seu carro é " + cor
				+ " a velocidade do seu carro é " + velocidade + "km/h");
	}

}
