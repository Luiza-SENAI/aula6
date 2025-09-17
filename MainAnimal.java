package Aula6;

public class MainAnimal {

	public static void main(String[] args) {

		Animal pintinho = new Animal();

		pintinho.setNome("Roberto");
		pintinho.setCor("Rosa");
		pintinho.setPeso("80 gramas");
		pintinho.setRaca("New Hampshire");
		pintinho.setTamanho("Pequeno");

		System.out.println("Nome: " + pintinho.getNome());
		System.out.println("Cor: " + pintinho.getCor());
		System.out.println("Peso: " + pintinho.getPeso());
		System.out.println("Raça: " + pintinho.getRaca());
		System.out.println("Tamanho: " + pintinho.getTamanho());
	}

}
