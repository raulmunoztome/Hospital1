import java.time.LocalDate;
import java.util.regex.Pattern;

public class Paciente extends Persona {

	private String codiPaciente;
	private String historialM;
	
	private static int PACIENTES_CREADOS = 0;

	public Paciente(String nom, String dni, String telefon, LocalDate dataNaixement, String codi) throws Exception {
		super(nom, dni, telefon, dataNaixement);
		if(verificarCodiPacient(codi)) this.codiPaciente = codi;
		else throw new Exception("Error en el código del paciente");
		++PACIENTES_CREADOS;

	}
	public Paciente(String nom, String dni, String telefon, LocalDate dataNaixement, String codi, String historial) throws Exception {
		super(nom, dni, telefon, dataNaixement);
		if(verificarCodiPacient(codi)) this.codiPaciente = codi;
		else throw new Exception("Error en el código del paciente");
		this.historialM = historial;
		++PACIENTES_CREADOS;
	}
	
	
	public String getCodi() {
		return codiPaciente;
	}

	public void setCodi(String codi) {
		this.codiPaciente = codi;
	}

	public String getHistorialM() {
		return historialM;
	}

	public void setHistorialM(String historialM) {
		this.historialM = historialM;
	}

	public static int getPACIENTES_CREADOS() {
		return PACIENTES_CREADOS;
	}

	public static void setPACIENTES_CREADOS(int pACIENTES_CREADOS) {
		PACIENTES_CREADOS = pACIENTES_CREADOS;
	}
	
	public static boolean verificarCodiPacient(String cod) {
		
		return Pattern.matches("[A-Z]{3}[0-9]{8}", cod); 
	}
	
}
