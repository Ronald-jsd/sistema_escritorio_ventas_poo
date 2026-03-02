package clases;

import arreglos.ArrayVenta;
import utils.Utils;

import java.util.ArrayList;

public class ReporteVentas extends Reporte {
	private final ArrayVenta arrayVenta;

	public ReporteVentas(ArrayVenta arrayVenta) {
		this.arrayVenta = arrayVenta;
	}

	@Override
	public ArrayList<Object[]> obtenerDatos() {
		ArrayList<Object[]> datos = new ArrayList<>();
		ArrayList<Venta> ventas = arrayVenta.obtenerVentas();
		for (Venta venta : ventas) {
			double subtotal = venta.obtenerSubtotal();
			double igv = venta.obtenerIGV();
			double total = venta.obtenerTotal();
			datos.add(new Object[] { venta.getCodigoVenta(), venta.getCodigoCliente(), venta.getCodigoProducto(),
					venta.getFecha(), Utils.formatear2Decimales(subtotal), Utils.formatear2Decimales(igv),
					Utils.formatear2Decimales(total) });
		}
		return datos;
	}
}