import java.time.LocalDate;
import java.time.LocalTime;
import java.time.Period;

public class Cita {
	
	private Paciente pacient;
	private Doctor doctor;
	private LocalDate data;
	private LocalTime hora;
	public enum estados{
		PENDENT,CANCELADA,CONFIRMADA
	}
	public estados estado;
	
	public Cita(Paciente pacient, Doctor doctor, LocalDate data, LocalTime hora) throws Exception {
		this.pacient = pacient;
		this.doctor = doctor;
		if(Period.between(LocalDate.now(),data).getDays()<0)throw new Exception("Verifica la fecha de la cita");
		this.data = data;
		this.hora = hora;
		this.estado = estados.PENDENT;
		this.correspondeEdad();
	}

	public Paciente getPacient() {
		return pacient;
	}

	public void setPacient(Paciente pacient) {
		this.pacient = pacient;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public LocalDate getData() {
		return data;
	}

	public void setData(LocalDate data) {
		this.data = data;
	}

	public LocalTime getHora() {
		return hora;
	}

	public void setHora(LocalTime hora) {
		this.hora = hora;
	}

	public estados getEstado() {
		return estado;
	}

	public void setEstado(estados estado) {
		this.estado = estado;
	}
	@Override
	public String toString() {
		return "Fecha de la cita : "+this.getData()+" a las "+this.hora.getHour()+" | Con el doctor: "+this.doctor.getNom()+"\n";
	}
	
	public void confirmarCita() {
		this.setEstado(estado.CONFIRMADA);
		
	}
	public void cancelarCita() throws Exception {
		
		if(this.getEstado()== estado.PENDENT) this.setEstado(estado.CANCELADA);
		
		else throw new Exception("No se puede cancelar porque ya se ha realizado la visita");
	}
	
	public boolean correspondeEdad() throws Exception {
		LocalDate ano = this.pacient.getDataNaixement();
		int edad = Period.between(ano, LocalDate.now()).getYears();
		if(edad <= this.doctor.getEspecialidad().getEdadMax()) {
			if(edad >= this.doctor.getEspecialidad().getEdadMin()) {
				return true;
			}
		}
		throw new Exception("Tu edad no corresponde con la especialidad");
	}
}
