package Orientacao_de_objeto;

public class ObjetoCarros {

	public static void main(String[] args) {
		// Criando objetos da classe pessoa
		Carro carro1 = new Carro();

		// OBJETO1
		carro1.setCor("Amarelo");
		carro1.setAltura("130cm");
		carro1.setNome("Lancer");
		carro1.setMarca("Mitsubishi");
		carro1.setAno("2008");

		// chamando o método get() para apresentar os objetos
		System.out.println("-----OBJETO1-----");
		System.out.println(carro1.getCor());
		System.out.println(carro1.getAltura());
		System.out.println(carro1.getNome());
		System.out.println(carro1.getMarca());
		System.out.println(carro1.getAno());
		System.out.println(carro1.acelerar());
	
	}

}
