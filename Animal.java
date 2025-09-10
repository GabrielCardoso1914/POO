package POO.modificadores;

public class Animal {
	private String nome;
	private String especie;
	private String cor;
	private String tamanho;
	private String peso;

	protected String getNome() {
		return nome;
	}

	protected void setNome(String nome) {
		this.nome = nome;
	}

	protected String getEspecie() {
		return especie;
	}

	protected void setEspecie(String especie) {
		this.especie = especie;
	}

	protected String getPeso() {
		return peso;
	}

	protected void setPeso(String peso) {
		this.peso = peso;
	}

	protected String getCor() {
		return cor;
	}

	protected void setCor(String cor) {
		this.cor = cor;
	}

	protected String getTamanho() {
		return tamanho;
	}

	protected void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}

}
