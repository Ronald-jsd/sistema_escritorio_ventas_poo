package clases;

import java.util.ArrayList;

import arreglos.ArrayProducto;
import arreglos.ArrayVenta;

public class ReporteProductosUnidadesVendidas extends Reporte {
	private final ArrayProducto arrayProducto;
	private final ArrayVenta arrayVenta;

	public ReporteProductosUnidadesVendidas(ArrayProducto arrayProducto, ArrayVenta arrayVenta) {
		this.arrayProducto = arrayProducto;
		this.arrayVenta = arrayVenta;
	}

	@Override
	public ArrayList<Object[]> obtenerDatos() {
		ArrayList<Object[]> datos = new ArrayList<>();
		ArrayList<Producto> productos = arrayProducto.obtenerProductos();
		for (Producto producto : productos) {
			int unidadesVendidas = arrayVenta.obtenerUnidadesVendidas(producto.getCodigoProducto());
			datos.add(new Object[] { producto.getCodigoProducto(), producto.getNombre(), unidadesVendidas });
		}
		return datos;
	}
}