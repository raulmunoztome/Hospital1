import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Hospital {

	public static void main(String[] args) {
		//realizado con la opcion del eclipse, se han movido un poco
		/*
		 * String dniP, nomP, tlfP, dataNaixement, codiP; Persona primera;
		 * System.out.println("Creacion del paciente: "); Scanner sc = new
		 * Scanner(System.in); System.out.println("Introduce tu DNI: "); dniP =
		 * sc.nextLine();
		 * if(Persona.validarDNI(dniP){ 
			 * System.out.println("Introduce tu nombre: "); nomP =
			 * sc.nextLine(); System.out.println("introduce tu teléfono: "); tlfP =
			 * sc.nextLine();
			 * System.out.println("Introduce tu fecha de nacimiento (dd/mm/aaaa): ");
			 * dataNaixement = sc.nextLine();
			 * System.out.println("Introduce tu código de paciente: "); codiP =
			 * sc.nextLine(); DateTimeFormatter formato =
			 * DateTimeFormatter.ofPattern("dd/MM/yyyy"); LocalDate fecha_formato =
			 * LocalDate.parse(dataNaixement, formato); try {
			 * 
			 * primera = new Paciente(nomP, dniP, tlfP, fecha_formato, codiP);
			 * System.out.println(primera);
			 * 
			 * } catch (Exception e) {
			 * 
			 * System.out.println(e.getMessage()+"\n"); }
		 * }
		 */
		
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate fecha_prueba = LocalDate.parse("23/04/1994", formato);
		try {
			System.out.println("PACIENTES :");
			
			Paciente p1 = new Paciente("maria","52198720J","645424804",fecha_prueba,"MED12345678");
			System.out.println(p1);
			Paciente p2 = new Paciente("manolo","47667949N","635695619",fecha_prueba,"MED23456789","Malo desde pequeño");
			System.out.println(p2);
			
			Especialidad e1 = new Especialidad("Traumatologia","Cosas de los huesos",14,99);
			Especialidad e2 = new Especialidad("Pediatria","Especialidad para menores de 14",0,14);
			
			System.out.println("DOCTORES: ");
			Doctor d1 = new Doctor("Enrique","52198720J","666555777",fecha_prueba,e1);
			Doctor d2 = new Doctor("Laura","47667949N","678876988",fecha_prueba,e2);
			System.out.println(d1+"\n"+d2);
			System.out.println("PACIENTES CREADOS: \n"+Paciente.getPACIENTES_CREADOS());
			
			Cita c1 = new Cita(p1,d1,LocalDate.now().plusDays(10),LocalTime.now().plusHours(1));
			if(c1.correspondeEdad())System.out.println("El pacient "+c1.getPacient().getNom()+" ha reservado cita con "+c1.getDoctor().getNom()+" con fecha "+c1.getData()+" hora:"+c1.getHora().getHour());
			Cita c2 = new Cita(p2,d1,LocalDate.now().plusDays(2),LocalTime.now().plusHours(1));
			if(c2.correspondeEdad())System.out.println("El pacient "+c2.getPacient().getNom()+" ha reservado cita con "+c2.getDoctor().getNom()+" con fecha "+c2.getData()+" hora:"+c2.getHora().getHour());
			System.out.println("Historial médico de "+c2.getPacient().getNom()+" es: "+c2.getPacient().getHistorialM());
			c1.cancelarCita();
			if(c1.getEstado() == Cita.estados.CANCELADA) System.out.println("Cita cancelada: "+c1);
			System.out.println("El estado de la cita de "+c1.getPacient().getNom()+" amb el doctor "+c1.getDoctor().getNom()+" está marcada como: "+c1.getEstado());
			
		} catch (Exception e) {
			
			System.out.println(e.getMessage()+"\n");
		}

	}

}
