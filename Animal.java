package Orientacao_de_objeto;

public class Animal {
	String cor;
	String especie;
	String tamanho;
	String vida;

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getEspecie() {
		return especie;

	}

	public void setEspecie(String especie) {
		this.especie = especie;

	}

	public String getTamanho() {
		return tamanho;
	}

	public void setTamanho(String tamanho) {
		this.tamanho = tamanho;
	}

	public String getVida() {
		return vida;
	}

	public void setVida(String vida) {
		this.vida = vida;
	}

	public String movendoFrente() {
		return "Andando";
	}

	public String Comendo() {
		return "Comendo";
	}

	public String Dormir() {
		return "Dormindo";
	}

	public String Grunindo() {
		return "Soltando grunhidos";
	}

}
