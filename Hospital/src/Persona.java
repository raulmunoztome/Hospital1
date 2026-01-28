import java.time.LocalDate;

public class Persona {
	
	private String nom;
	private String dni;
	private String telefon;
	private LocalDate dataNaixement;
	
	public Persona(String nom, String dni, String telefon, LocalDate dataNaixement) throws Exception {

		this.nom = nom;
		if(verificarDNI(dni)) this.dni = dni;
		else throw new Exception("Error en el DNI");
		this.telefon = telefon;
		this.dataNaixement = dataNaixement;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getTelefon() {
		return telefon;
	}

	public void setTelefon(String telefon) {
		this.telefon = telefon;
	}

	public LocalDate getDataNaixement() {
		return dataNaixement;
	}

	public void setDataNaixement(LocalDate dataNaixement) {
		this.dataNaixement = dataNaixement;
	}
	
	public static boolean verificarDNI(String dni) {
		if (dni == null || dni.isEmpty()) {
	        return false;
	    }
		
		char[] letrasDNI = {'T','R','W','A','G','M','Y','F','P','D','X','B','N','J','Z','S','Q','V','H','L','C','K','E'};
		char letra = dni.toUpperCase().charAt(dni.length()-1);
		int numeros = Integer.parseInt(dni.substring(0, dni.length()-1));
		int comprobar = numeros % 23;
	
		if(letra == letrasDNI[comprobar]) {
				return true;
			}
		return false;
		
	}
	@Override
	public String toString() {
		return "Nom: "+this.getNom()+" | DNI: "+this.getDni()+" | TLF: "+this.getTelefon()+"\n";
	}
	
	
}
