
public class NIF {
	private int numero ; 
	private char letra ;
	
	/**
	 * constructor del nif con letra 
	 * @param num
	 * @param letra
	 */
	public NIF(int num , String letra) {
		this.numero = num; 
		this.letra = letra.toUpperCase().charAt(0) ;  
	}
	
	/**
	 * constructor del nif sin letra 
	 * @param num
	 */
	public NIF(int num) {
		this.numero = num ; 
		this.letra = calculiLletra(num);
	}


	/**
	 * @return the numero
	 */
	public int getNumero() {
		return numero;
	}
	/**
	 * @param numero the numero to set
	 */
	public void setNumero(int numero) {
		this.numero = numero;
	}
	/**
	 * @return the letra
	 */
	public char getLetra() {
		return letra;
	}
	/**
	 * @param letra the letra to set
	 */
	public void setLetra(char letra) {
		this.letra = letra;
	} 

	/**
	 * metoda para calcular la lletra a traves del nif  
	 * @param num
	 * @return
	 */
	private char calculiLletra(int num) {
		char[] arrayletras = {'T' , 'R' , 'W' , 'A' , 'G' , 'M' , 'Y' , 'F' , 'P' , 'D' , 'X' , 'B' , 'N' , 'J' , 'Z' , 'S' ,'Q' ,'V' , 'H' , 'L' , 'C' , 'K' , 'E'}; // array de les letras del nif 
		int suma = 0 ; // varibale donde vamos a sumar les numero del nif 
		int numero = 0; // array para guardar les numeros del nif separados 
		int cantidad = 0 ; 

		while(num != 0) { // bucle acaba cuando el numero es igual a 0 
			numero = num%10 ; // guardar el ultim numero del nif 
			suma = suma + numero * (int)(Math.pow(10, cantidad)) ; // sumar el numero en la suma 
			num = num/10; // dividir el numero del nif per 10 para guardar el seguiente numero 
			cantidad++; // incrementar el variable 
		}

		int letra = suma%23 ; // la posicion de la letra del array es el recido de la suma entre 23
		return arrayletras[letra]; // devuelve la letra del nif 
	}
	
	/**
	 * mostrar el nif completo 
	 */
	public String toString() {
		return this.numero +"-"+this.letra;
	}
}
