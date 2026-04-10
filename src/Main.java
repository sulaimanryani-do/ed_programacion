import java.util.Scanner;

public class Main {

	public static Scanner sc = new Scanner(System.in);
	public static Data data = new Data();
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		tresPersonas();		
	
	}
	
	public static void tresPersonas() {
		int dia = 0 ; 
		int mes = 0 ; 
		int ano = 0 ; 
		for(int i = 0 ; i < 3 ; i++) {
		System.out.println("Introdueix tu nom :");
		String nom = sc.next();
		do{
			System.out.println("Introdueix tu fecha de naixement (dd/mm/aaaa):");
			dia = sc.nextInt();
			mes = sc.nextInt(); 
			ano = sc.nextInt();
			if(!(data.dataCorecta(dia, mes, ano))) {
				System.out.println("FECHA INCORECTA");
			}
		}while(!(data.dataCorecta(dia , mes , ano)));
			
		System.out.println("Introdueix tu NIF (Sin Letra) : ");
		int nif = sc.nextInt();
		Persona person = new Persona(nom , dia , mes , ano , nif);
		System.out.println(person);
		}
	}

}
