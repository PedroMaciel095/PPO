package Orientacao_de_objeto;

public class Aviao {

	String cor;
	String tipo;
	String capacidade;
	String turbinas;

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getTipo() {
		return tipo;

	}

	public void setTipo(String tipo) {
		this.tipo = tipo;

	}

	public String getCapacidade() {
		return capacidade;
	}

	public void setCapacidade(String capacidade) {
		this.capacidade = capacidade;
	}

	public String getTurbinas() {
		return turbinas;
	}

	public void setTurbinas(String turbinas) {
		this.turbinas = turbinas;
	}

	public String movendoFrente() {
		return "Decolando";
	}

	public String movendoTras() {
		return "No ar";
	}

	public String acionarPouso() {
		return "Pousando";
	}

}
