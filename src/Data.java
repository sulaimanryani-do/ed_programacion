
public class Data {

	private int dia ; 
	private int mes ; 
	private int ano ; 

	/**
	 * @return the dia
	 */
	public int getDia() {
		return dia;
	}

	/**
	 * @param dia the dia to set
	 */
	public void setDia(int dia) {
		switch (mes) {
		case  1 , 3 , 5 , 7, 8 , 10 , 12:
			if(dia < 0 || dia > 31) {
				dia = 1;
			}
			break;
		case 4 , 6 , 9 , 11 :
			if(dia < 0 || dia > 30 ) {
				dia = 1; 
			}
		break;
		case 2:
			if(this.ano % 4 == 0 && (dia < 0 || dia > 29)) {
				dia = 1;
			}else if (this.ano % 4 != 0 && (dia < 0 || dia > 28)) {
				dia = 1 ; 
			}
		default:
			break; 
		}
		this.dia = dia;
	}

	/**
	 * @return the mes
	 */
	public int getMes() {
		return mes;
	}

	/**
	 * @param mes the mes to set
	 */
	public void setMes(int mes) {
		if(mes < 0 || mes > 12) {
			mes = 1 ; 
		}
		this.mes = mes;
	}

	/**
	 * @return the ano
	 */
	public int getAno() {
		return ano;
	}

	/**
	 * @param ano the ano to set
	 */
	public void setAno(int ano) {
		if (ano < 0 ) {
			ano = 2021 ; 
		}
		this.ano = ano;
	}

	public Data(int dia , int mes , int ano) {
		setMes(mes); 
		setDia(dia) ; 
		setAno(ano)  ; 
	}

	public Data() {
		this.dia = 1 ; 
		this.mes = 1 ; 
		this.ano = 2021 ; 
	}  

	
	/**
	 * motoda retorna false si la fecha esta incorecta y true si es corecta 
	 * @param dia
	 * @param mes
	 * @param ano
	 * @return
	 */
	public boolean dataCorecta(int dia , int mes , int ano) {
		boolean corecto = false; 
		switch (mes) { 
		case 1 , 3 , 5 , 7, 8 , 10 , 12: // si el mes es 1 or 3 or 5 or 7 or 8 or 10 or 12
			if(dia >= 1 && dia <= 31) { // si la dia es entre 1 y 31 que son les dias de estes meses
				corecto = true; // cambiar el valor a true 
			} 
		break;
		case 2 : // si el mes es 2 
			if(ano % 4 == 0 && (dia > 0 && dia < 30)) { // si el ano es bisiesto y les dia entre 1 y 29 
				corecto = true ; // cambiar el valor a true 
			}else if (ano % 4 != 0 && (dia > 0 && dia < 29)) { // si el ano no es bisiesto y les dia entre 1 y 28 
				corecto = true ; // cambiar el valor a true 
			}
			break;
		case 4 , 6 , 9 , 11 : // si el mes es 4 or 6 or 9 or 11
			if(dia >= 1 && dia <= 30) { // si la dia es entre 1 y 30 
				corecto = true; // cambiar el valor a true 
			}
		break;
		default:
		}

		return corecto ; // returna true o false 

	}

	/**
	 * metoda para sumar un dia a la fecha 
	 */
	public void dataPerEndema() {

		switch (this.mes) {
		case 1 , 3 , 5 , 7, 8 , 10 : // si el mes es 1 or 3 or 5 or 7 or 8 or 10 
			if(this.dia == 31) { // si la dia igual a 31 que es la ultim dia de estes meses
				this.dia = 1; // cambiar el valor de dia a 1
				this.mes++; // sumar 1 al mes 
			}else { // si la dia no es igual a 31 
				this.dia++; // sumar 1 al dia 
			}
		break;
		case 4 , 6 , 9 , 11: // si el mes es 4 or 6 or 9 or 11
			if(this.dia == 30) { // si la dia igual a 30 que es la ultim dia de estes meses
				this.dia = 1 ; // cambiar el valor de dia a 1 
				this.mes++;// sumar 1 al mes 
			}else { // si la dia no es igual a 30 
				this.dia++; // sumar 1 al dia 
			}
		break;
		case 2 : // si el mes es 2
			if(ano % 4 == 0 && dia == 29) { // si el ano es bisieste y la dia igual a 29 que es la ultim dia de este mes en este mes 
				this.dia = 1; // cambiar el valor del dia a 1 
				this.mes++; // sumar 1 al mes 
			}else if (ano % 4 != 0 && this.dia == 28 ) { // si el ano no es bisieste y la dia igual a 28 que es el ultim dia de este mes 
				this.dia = 1 ; // cambiar el valor del dia a 1 
				this.mes++; // sumar 1 al mes 
			}else { // si no completan suma 1 al dia 
				this.dia++;
			}
		case 12 : // si el mes es 12
			if(this.dia == 31) { // si la dia 31 que es la ultim dia del mes 
				this.dia = 1 ; // cambiar el valor del dia a 1 
				this.mes = 1 ; // cambiar el valor del mes a 1 
				this.ano++; // sumar 1 al ano 
			}else { // si la dia no es igual a 31 
				this.dia++; // sumar 1 al dia 
			}

		default:
			break;
		}


	}

	/**
	 * metod para mostrar la fecha 
	 */
	public String toString() {
		return this.dia + "/" + this.mes + "/" + this.ano ;  
	}
}




