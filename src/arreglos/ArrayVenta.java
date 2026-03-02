package arreglos;

import java.io.*;
import clases.Venta;
import java.util.ArrayList;

public class ArrayVenta {

	private ArrayList<Venta> ventas;
	private String ruta = System.getProperty("user.dir");

	public ArrayVenta() {
		ventas = new ArrayList<Venta>();
		cargarVentas();
	}

	public void adicionar(Venta x) {
		ventas.add(x);
		grabarVentas();
	}

	public int tamanio() {
		return ventas.size();
	}

	public Venta obtener(int i) {
		return ventas.get(i);
	}

	public Venta buscar(int codigoCliente, int codigoProducto) {
		Venta x;
		for (int i = 0; i < tamanio(); i++) {
			x = obtener(i);
			if (x.getCodigoCliente() == codigoCliente
                    && x.getCodigoProducto() == codigoProducto) {
				return x;
			}
		}
		return null;
	}

	public void eliminar(Venta x) {
		ventas.remove(x);
		grabarVentas();
	}

	public void actualizarArchivo() {
		grabarVentas();
	}

	private void grabarVentas() {
		try {
			PrintWriter pw;
			String linea;
			Venta x;
			pw = new PrintWriter(
                    new FileWriter("%s/src/datos/ventas.txt".formatted(ruta)));
			for (int i = 0; i < tamanio(); i++) {
				x = obtener(i);
				linea = x.getCodigoVenta() + ";" +
                        x.getCodigoCliente() + ";" +
                        x.getCodigoProducto() + ";" +
                        x.getCantidad() + ";" +
                        x.getPrecio() + ";" +
                        x.getFecha();
				pw.println(linea);
			}
			pw.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void cargarVentas() {
		try {
			BufferedReader br;
			String linea;
			String[] s;
			br = new BufferedReader(new FileReader("%s/src/datos/ventas.txt".formatted(ruta)));
			while ((linea = br.readLine()) != null) {
				s = linea.split(";");
				int codigoVenta = Integer.parseInt(s[0].trim());
				int codigoCliente = Integer.parseInt(s[1].trim());
				int codigoProducto = Integer.parseInt(s[2].trim());
				int cantidadUnidades = Integer.parseInt(s[3].trim());
				double precioUnitario = Double.parseDouble(s[4].trim());
				String fechaVenta = s[5].trim();
				adicionar(new Venta(
                        codigoVenta,
                        codigoCliente,
                        codigoProducto,
                        cantidadUnidades,
                        precioUnitario,
						fechaVenta
                        )
                );
			}
			br.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void actualizarCorrelativo() {
		grabarCorrelativo();
	}

	public String obtenerCorrelativo() {
		try {
			BufferedReader br;
			br = new BufferedReader(new FileReader("%s/src/datos/correlativos.txt".formatted(ruta)));
			br.readLine();
			br.readLine();
			String terceraLinea = br.readLine();
			br.close();
			return terceraLinea.trim();
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	private void grabarCorrelativo() {
		try {
			BufferedReader br;
			br = new BufferedReader(
                    new FileReader("%s/src/datos/correlativos.txt".formatted(ruta))
            );
			String primerElemento = br.readLine();
			String segundoElemento = br.readLine();
			int tercerElemento = Integer.parseInt(br.readLine()) + 1;
			br.close();

			PrintWriter pw = new PrintWriter(
                    new FileWriter(ruta + "/src/datos/correlativos.txt")
            );
			pw.println(primerElemento);
			pw.println(segundoElemento);
			pw.println(tercerElemento);
			pw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public ArrayList<Venta> obtenerVentas() {
		return ventas;
	}

	public int obtenerUnidadesVendidas(int codigoProducto) {
		int total = 0;
		for (Venta venta : ventas) {
			if (venta.getCodigoProducto() == codigoProducto) {
				total += venta.getCantidad();
			}
		}
		return total;
	}

	public double obtenerImporteTotal(int codigoProducto) {
		double total = 0;
		for (Venta venta : ventas) {
			if (venta.getCodigoProducto() == codigoProducto) {
				total += venta.obtenerTotal();
			}
		}
		return total;
	}

	public boolean productoVentaAsociada(int codigoProducto) {
		for (Venta venta : ventas) {
			if (venta.getCodigoProducto() == codigoProducto) {
				return true;
			}
		}
		return false;
	}

	public boolean clienteVentaAsociada(int codigoCliente) {
		for (Venta venta : ventas) {
			if (venta.getCodigoCliente() == codigoCliente) {
				return true;
			}
		}
		return false;
	}
}