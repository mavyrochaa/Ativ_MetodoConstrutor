package Estrutura_MetodoConstrutor;

public class ConstrutorConsulta {

	public static void main(String[] args) {
		
		System.out.println("--- PACIENTE 1 ---");
		Consulta paciente1 = new Consulta();
		paciente1.setNomePaciente("Bia");
		paciente1.setData("20 de agosto");
		System.out.println("Paciente "+ paciente1.getNomePaciente()+ " sua consulta é " + paciente1.getData());
		System.out.println("   ");
		
		System.out.println("--- PACIENTE 2 ---");
		Consulta paciente2 = new Consulta("Iza", "03 de outubro", "Dr.Bruna");
		System.out.println("Paciente "+ paciente2.getNomePaciente()+ " sua consulta é " + paciente2.getData()+ " com " + paciente2.getNomeDentista() );
		System.out.println("   ");
		
		System.out.println("--- PACIENTE 3 ---");
		Consulta paciente3 = new Consulta("Luiza");
		System.out.println("O nome da paciente é " + paciente3.getNomePaciente());
		System.out.println("   ");
		
		System.out.println("--- PACIENTE 4 ---");
		Consulta paciente4 = new Consulta("Dr.Lucca");
		System.out.println("O dentista é " + paciente4.getNomeDentista());

	}

}
