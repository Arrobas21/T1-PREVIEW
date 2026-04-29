package caso1;

public class Taxi {
	
	private int placa;
	private String modelo;
	private double kilometraje;
	public Taxi(int placa, String modelo, double kilometraje) {
		this.placa = placa;
		this.modelo = modelo;
		this.kilometraje = kilometraje;
	}
	public int getPlaca() {
		return placa;
	}
	public void setPlaca(int placa) {
		this.placa = placa;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public double getKilometraje() {
		return kilometraje;
	}
	public void setKilometraje(double kilometraje) {
		this.kilometraje = kilometraje;
	}
	
	
	
	

}
