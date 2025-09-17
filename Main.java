package Aula6;

public class Main {

	public static void main(String[] args) {

		Estado RJ = new Estado();

		RJ.setNome("Rio de Janeiro");
		RJ.setSigla("RJ");

		Cidade Buzios = new Cidade();

		Buzios.setNome("Búzios");
		Buzios.setEstado(RJ);

		endereco endereco = new endereco();
		endereco.setRua("Estr. da Usina Velha");
		endereco.setNumero(294);
		endereco.setBairro("Village de Búzios");
		endereco.setCep("28950-255");
		endereco.setCidade(Buzios);

		System.out.println("Endereço: " + endereco.getRua() + "-" + endereco.getNumero());
		System.out.println("Bairro: " + endereco.getBairro());
		System.out.println("CEP: " + endereco.getCep());
		System.out.println("Cidade: " + endereco.getCidade().getNome());
		System.out.println("Estado: " + endereco.getCidade().getEstado().getNome() + "("
				+ endereco.getCidade().getEstado().getSigla());

	}

}
