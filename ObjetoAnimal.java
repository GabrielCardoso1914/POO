package POO.modificadores;

import java.util.Scanner;

public class ObjetoAnimal {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		Animal animal = new Animal();
		String cor, nome, especie, tamanho, peso;
		System.out.println("Informe a cor do animal");
		cor = ler.next();
		System.out.println("Informe o nome do animal");
		nome = ler.next();
		System.out.println("Informe o peso do animal");
		peso = ler.next();
		System.out.println("Informe o tamanho do animal");
		tamanho = ler.next();
		System.out.println("Informe a especie do animal");
		especie = ler.next();
		System.out.println("O nome do animal é " + nome + " a cor do animal é " + cor + " a especie do animal é "
				+ especie  + " o tamanho do animal é " + tamanho + "cm" + " o peso do animal é " + peso + "kg");
	}

}
