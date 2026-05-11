package org.cuatrovientos.ed;

import java.util.ArrayList;

public class Factura {
	
	ArrayList<Producto> productos = new ArrayList<Producto>();
	private float importe;
	
	public Factura(float importe) {
		this.importe = importe;
	}
	public Factura() {;
	}

	    public float totalFactura() {
	        return importe;
	    }

	    public float aplicarIva(float iva) {
	        return importe + (importe * iva);
	    }
	public void meterProducto(Producto p) {
		if (productos.contains(p)) {
			System.out.println("Ya existe este producto");
		return;
		}
		productos.add(p);
		System.out.println("Producto añadido");
		return;
	}
	

	    

	   
	
}
