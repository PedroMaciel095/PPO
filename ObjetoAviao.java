package Orientacao_de_objeto;

public class ObjetoAviao {

	public static void main(String[] args) {
		// Criando objetos da classe Aviao
		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();
		Aviao aviao3 = new Aviao();
		Aviao aviao4 = new Aviao();
		
		//Objeto1
		aviao1.setCor("Cinza");
		aviao1.setTipo("Comercial");
		aviao1.setCapacidade("660 Pessoas");
		aviao1.setTurbinas("2 Turbinas");
		
		//Objeto2
		aviao2.setCor("Camuflado");
		aviao2.setTipo("Militar");
		aviao2.setCapacidade("60 Pessoas");
		aviao2.setTurbinas("4 Turbinas");
		
		//Objeto3
		aviao3.setCor("Preto");
		aviao3.setTipo("Caça");
		aviao3.setCapacidade("1 Pessoa");
		aviao3.setTurbinas("4 Turbinas");
		
		//Objeto4
		aviao4.setCor("Branco");
		aviao4.setTipo("Cargueiro");
		aviao4.setCapacidade("2 Toneladas");
		aviao4.setTurbinas("6 Turbinas");
		
		System.out.println("-----AVIAO1-----");
		System.out.println(aviao1.getCor());
		System.out.println(aviao1.getTipo());
		System.out.println(aviao1.getCapacidade());
		System.out.println(aviao1.getTurbinas());
		System.out.println("  ");
		System.out.println("ACOES :");
		System.out.println(aviao1.movendoFrente());
		System.out.println(aviao1.movendoTras());
		System.out.println(aviao1.acionarPouso());
		System.out.println("  ");
		
		System.out.println("-----AVIAO2-----");
		System.out.println(aviao2.getCor());
		System.out.println(aviao2.getTipo());
		System.out.println(aviao2.getCapacidade());
		System.out.println(aviao2.getTurbinas());
		System.out.println("  ");
		System.out.println("ACOES :");
		System.out.println(aviao2.movendoFrente());
		System.out.println(aviao2.movendoTras());
		System.out.println(aviao2.acionarPouso());
		System.out.println("  ");
		
		System.out.println("-----AVIAO3-----");
		System.out.println(aviao3.getCor());
		System.out.println(aviao3.getTipo());
		System.out.println(aviao3.getCapacidade());
		System.out.println(aviao3.getTurbinas());
		System.out.println("  ");
		System.out.println("ACOES :");
		System.out.println(aviao3.movendoFrente());
		System.out.println(aviao3.movendoTras());
		System.out.println(aviao3.acionarPouso());
		System.out.println("  ");
		
		System.out.println("-----AVIAO4-----");
		System.out.println(aviao4.getCor());
		System.out.println(aviao4.getTipo());
		System.out.println(aviao4.getCapacidade());
		System.out.println(aviao4.getTurbinas());
		System.out.println("   ");
		System.out.println("ACOES :");
		System.out.println(aviao4.movendoFrente());
		System.out.println(aviao4.movendoTras());
		System.out.println(aviao4.acionarPouso());
		System.out.println("  ");

	}

}
