package Orientacao_de_objeto;

public class Carro {

	String cor;
	String altura;
	String nome;
	String marca;
	String ano;

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getAltura() {
		return altura;
	}

	public void setAltura(String altura) {
		this.altura = altura;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getAno() {
		return ano;
	}

	public void setAno(String ano) {
		this.ano = ano;
	}

	public String acelerar() {
		return "acelerando";
	}

	public String estacionar() {
		return "estacionando";
	}

	public String acionarLimpador() {
		return "limpando";
	}

	public int acionarTurbo() {
		return 220;
	}

	public int acionarTurbo2() {
		return 320;
	}
}
