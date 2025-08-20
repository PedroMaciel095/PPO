package Orientacao_de_objeto;

public class ObjetoAnimal {

	public static void main(String[] args) {

		// Criando objetos da classe Aviao
		Animal vaca = new Animal();
		Animal cabrita = new Animal();
		Animal cachorro = new Animal();
		Animal coelho = new Animal();
		Animal galinha = new Animal();

		// Objeto1
		vaca.setCor("Malhada");
		vaca.setEspecie("Gado bovino");
		vaca.setTamanho("140cm");
		vaca.setVida("15 - 25 anos");

		// Objeto2
		cabrita.setCor("Branco");
		cabrita.setEspecie("Toggenburg");
		cabrita.setTamanho("85cm");
		cabrita.setVida("15 - 18 anos");

		// Objeto3
		cachorro.setCor("Preto");
		cachorro.setEspecie("Border Collie");
		cachorro.setTamanho("56cm");
		cachorro.setVida("12 - 15 anos");

		// Objeto4
		coelho.setCor("Cinza");
		coelho.setEspecie("Mini Lop");
		coelho.setTamanho("35cm");
		coelho.setVida("8 - 10 anos");

		// Objeto5
		galinha.setCor("Branca");
		galinha.setEspecie("Sussex");
		galinha.setTamanho("65cm");
		galinha.setVida("6 - 8 anos");

		System.out.println("-----Vaca-----");
		System.out.println(vaca.getCor());
		System.out.println(vaca.getEspecie());
		System.out.println(vaca.getTamanho());
		System.out.println(vaca.getVida());
		System.out.println("  ");
		System.out.println("Ações :");
		System.out.println(vaca.movendoFrente());
		System.out.println(vaca.Dormir());
		System.out.println(vaca.Comendo());
		System.out.println("  ");

		System.out.println("-----Cabrita-----");
		System.out.println(cabrita.getCor());
		System.out.println(cabrita.getEspecie());
		System.out.println(cabrita.getTamanho());
		System.out.println(cabrita.getVida());
		System.out.println("  ");
		System.out.println("Ações :");
		System.out.println(cabrita.movendoFrente());
		System.out.println(cabrita.Dormir());
		System.out.println(cabrita.Comendo());
		System.out.println("  ");

		System.out.println("-----Cachorro-----");
		System.out.println(cachorro.getCor());
		System.out.println(cachorro.getEspecie());
		System.out.println(cachorro.getTamanho());
		System.out.println(cachorro.getVida());
		System.out.println("  ");
		System.out.println("Ações :");
		System.out.println(cachorro.movendoFrente());
		System.out.println(cachorro.Dormir());
		System.out.println(cachorro.Comendo());
		System.out.println("  ");

		System.out.println("-----Coelho-----");
		System.out.println(coelho.getCor());
		System.out.println(coelho.getEspecie());
		System.out.println(coelho.getTamanho());
		System.out.println(coelho.getVida());
		System.out.println("  ");
		System.out.println("Ações :");
		System.out.println(coelho.movendoFrente());
		System.out.println(coelho.Dormir());
		System.out.println(coelho.Comendo());
		System.out.println("  ");

		System.out.println("-----Galinha-----");
		System.out.println(galinha.getCor());
		System.out.println(galinha.getEspecie());
		System.out.println(galinha.getTamanho());
		System.out.println(galinha.getVida());
		System.out.println("  ");
		System.out.println("Ações :");
		System.out.println(galinha.movendoFrente());
		System.out.println(galinha.Dormir());
		System.out.println(galinha.Comendo());
		System.out.println("  ");

	}

}
