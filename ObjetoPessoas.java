package Orientacao_de_objeto;

public class ObjetoPessoas {

	public static void main(String[] args) {
		// Criando objetos da classe pessoa
		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa();

		// OBJETO1
		pessoa1.setNome("Tom Cruise");
		pessoa1.setIdade(60);
		pessoa1.setEndereco("California, USA");
		pessoa1.setProfissao("Ator");
		pessoa1.setCPF("4.920-09");
		pessoa1.setRG("1234-5678");

		// OBJETO2
		pessoa2.setNome("Messi");
		pessoa2.setIdade(35);
		pessoa2.setEndereco("Miami, USA");
		pessoa2.setProfissao("Jogador de futebol");
		pessoa2.setCPF("8.818-42");
		pessoa2.setRG("8765-4321");

		// chamando o método get() para apresentar os objetos
		System.out.println("-----OBJETO1-----");
		System.out.println(pessoa1.getNome());
		System.out.println(pessoa1.getIdade());
		System.out.println(pessoa1.getEndereco());
		System.out.println(pessoa1.setProfissao());
		System.out.println(pessoa1.getCPF());
		System.out.println(pessoa1.getRG());

		System.out.println("-----OBJETO2-----");
		System.out.println(pessoa2.getNome());
		System.out.println(pessoa2.getIdade());
		System.out.println(pessoa2.getEndereco());
		System.out.println(pessoa2.setProfissao());
		System.out.println(pessoa2.getCPF());
		System.out.println(pessoa2.getRG());
	}
}
