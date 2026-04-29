package arreglo;

import java.util.ArrayList;

import caso1.Taxi;

public class ArregloTaxis {
	
	private ArrayList<Taxi> tax ;

	public ArregloTaxis() {
		this.tax = new ArrayList<Taxi>();
		Taxi tax1 = new Taxi(1234, "TOYOTA", 500);
		Taxi tax2 = new Taxi(1235, "MERCEDES", 300);
		Taxi tax3 = new Taxi(1236,"BMW",400);
		this.tax.add(tax1);
		this.tax.add(tax2);
		this.tax.add(tax3);
	}
	
	
	
	public ArrayList<Taxi> getTax() {
		return tax;
	}


	public void Adicionar(Taxi taxi) {
		tax.add(taxi);
	}
	
	public int Cantidad() {
		return tax.size();
	}
	
	public Taxi Obtener(int i) {
		return tax.get(i);
	}
	
	public Taxi Buscar(int placa) {
		for (Taxi t: tax) 
		{
			if (t.getPlaca() == placa) return t;
		}
		return null;
	}
	
	public void Eliminar(Taxi taxi) {
		tax.remove(taxi);
	}
	
	public double PromedioKilometrajes() {
		
		int cant = tax.size();
		double suma = 0;
		for ( Taxi t : tax) 
		{
			suma += t.getKilometraje();
		}
		return suma / cant;
	}
	
	
	
	

}
