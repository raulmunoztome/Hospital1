import java.time.LocalDate;

public class Doctor extends Persona{
	
	private Especialidad especialidad;
	private String codiDoctor;
	
	private static int TOTAL_DOCTOR_CREADOS = 1;

	public Doctor(String nom, String dni, String telefon, LocalDate dataNaixement, Especialidad especialida) throws Exception {
		super(nom, dni, telefon, dataNaixement);
		this.codiDoctor = String.valueOf(TOTAL_DOCTOR_CREADOS);
		this.especialidad = especialida;
		++TOTAL_DOCTOR_CREADOS;
	}

	public Especialidad getEspecialidad() {
		return especialidad;
	}

	public void setEspecialidad(Especialidad especialidad) {
		this.especialidad = especialidad;
	}

	public String getCodiDoctor() {
		return codiDoctor;
	}

	public void setCodiDoctor(String codiDoctor) {
		this.codiDoctor = codiDoctor;
	}

	public static int getTOTAL_PACIENTES_CREADOS() {
		return TOTAL_DOCTOR_CREADOS;
	}

	public static void setTOTAL_PACIENTES_CREADOS(int tOTAL_CREADOS) {
		TOTAL_DOCTOR_CREADOS = tOTAL_CREADOS;
	}
	
	
	
}
