
public class Persona {
	
	
	
	private String nom ;
	private Data data ;
	private NIF dni ;
	
	/**
	 * constructor del persona
	 * @param nom
	 * @param any
	 * @param mes
	 * @param dia
	 * @param nif
	 */
	public Persona(String nom , int any , int mes , int dia , int nif) {
		this.nom = nom ; 
		this.data =	 new Data(any , mes , dia);
		this.dni = new NIF(nif) ; 
	}

	/**
	 * @return the nom
	 */
	public String getNom() {
		return nom;
	}

	/**
	 * @param nom the nom to set
	 */
	public void setNom(String nom) {
		this.nom = nom;
	} 
	
	
	/**
	 * para mostrar les dates de la persona 
	 */
	public String toString() {
		return this.nom +" - "+ this.data +" - "+ this.dni;
	}
	
}
