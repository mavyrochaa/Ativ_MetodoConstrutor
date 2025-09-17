package Estrutura_MetodoConstrutor;

public class ConstrutorPessoa {

	public static void main(String[] args) {
		
		System.out.println("--- PESSOA 1 ---");
		Pessoaa jogador1 = new Pessoaa();
		jogador1.setNome("Ronaldo");
		jogador1.setIdade(47);
		System.out.println(jogador1.getNome()+ " sua idade é " +jogador1.getIdade());
		System.out.println("   ");
		
		System.out.println("--- PESSOA 2 ---");
		Pessoaa jogador2 = new Pessoaa("Justin", 30);
		System.out.println(jogador2.getNome()+ " sua idade é "+ jogador2.getIdade());
		System.out.println("   ");
		
		System.out.println("--- PESSOA 3 ---");
		Pessoaa jogador3 = new Pessoaa("Cristiano Ronaldo");
		System.out.println(jogador3.getNome());
		System.out.println("   ");
		
		System.out.println("--- PESSOA 4 ---");
		Pessoaa jogador4 = new Pessoaa(99);
		System.out.println("idade de joao é "+ jogador4.getIdade());
	}
}
