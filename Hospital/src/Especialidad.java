
public class Especialidad {
	private String nom;
	private String descripcio;
	private int edadMin;
	private int edadMax;
	
	public Especialidad(String nom, String descripcio, int edadMin, int edadMax) {
		this.nom = nom;
		this.descripcio = descripcio;
		this.edadMin = edadMin;
		this.edadMax = edadMax;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getDescripcio() {
		return descripcio;
	}

	public void setDescripcio(String descripcio) {
		this.descripcio = descripcio;
	}

	public int getEdadMin() {
		return edadMin;
	}

	public void setEdadMin(int edadMin) {
		this.edadMin = edadMin;
	}

	public int getEdadMax() {
		return edadMax;
	}

	public void setEdadMax(int edadMax) {
		this.edadMax = edadMax;
	}
	@Override
	public String toString() {
		return "Especialidad: "+this.getNom()+" |  descripció: "+this.getDescripcio()+"\n";
	}
	
}
