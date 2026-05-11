package org.cuatrovientos.ed;
import static org.junit.jupiter.api.Assertions.assertEquals;


	
	public class ProductoTest {

		public void testNuevoProducto() {
		    Producto p = new Producto("pan", 0.50f, 1);
		    assertEquals("pan", p.getNombre());
		    assertEquals(0.50f, p.getPrecio());
		    assertEquals(1, p.getCantidad());
		}

		public void testPrecioTotalProducto() {
		    Producto p = new Producto("leche", 1.20f, 3);

		    float esperado = 1.20f * 3;
		    assertEquals(esperado, p.precioTotal());
		}

		public void testTotalFactura() {
		    Factura f = new Factura();

		    f.productos.add(new Producto("pan", 0.50f, 2));
		    f.productos.add(new Producto("leche", 1.20f, 1));

		    float esperado = 1.00f + 1.20f;
		    assertEquals(esperado, f.totalFactura());
		}

		public void testAplicarIva() {
		    Factura f = new Factura();

		    f.productos.add(new Producto("pan", 1.00f, 2));
		    float iva = 0.21f;

		    float esperado = 2.00f + (2.00f * iva);
		    assertEquals(esperado, f.aplicarIva(iva));
		}
	}


