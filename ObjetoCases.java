package Orientacao_de_objeto;

public class ObjetoCases {

	public static void main(String[] args) {
		// Criando objetos da classe pessoa
				Case case1 = new Case(); 

				// OBJETO1
				case1.setCor("Cinza");
				case1.setAltura("150cm");
				case1.setLargura("90cm");
				case1.setNome("Case de Notebooks");
				case1.setMarca("TES");

				// chamando o método get() para apresentar os objetos
				System.out.println("-----OBJETO1-----");
				System.out.println(case1.getCor());
				System.out.println(case1.getAltura());
				System.out.println(case1.getNome());
				System.out.println(case1.getMarca());
				System.out.println(case1.getlargura());
				System.out.println("-----AÇÕES-----");
				System.out.println(case1.movendoFrente());
				System.out.println(case1.alimentandoNotbooks());
			
			}

		}