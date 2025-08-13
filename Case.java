package Orientacao_de_objeto;

public class Case {
	String cor;
	String altura;
	String largura;
	String nome;
	String marca;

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

	public String getlargura() {
		return largura;
	}

	public void setLargura(String largura) {
		this.largura = largura;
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

	public String movendoFrente() {
		return "Deslocando para frente";
	}

	public String movendoTras() {
		return "Deslocando para trás";
	}

	public String acionarPorta() {
		return "Abrindo porta";
	}

	public String alimentandoNotbooks() {
		return "Notebooks Carregando";
	}

	public String trancado() {
		return "Case trancada";
	}
}
