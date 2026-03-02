package clases;

import arreglos.ArrayProducto;

import java.util.ArrayList;

public class ReporteProductosStockMinimo extends Reporte {
    private final ArrayProducto arrayProducto;

    public ReporteProductosStockMinimo(ArrayProducto arrayProducto) {
        this.arrayProducto = arrayProducto;
    }

    @Override
    public ArrayList<Object[]> obtenerDatos() {
        ArrayList<Object[]> datos = new ArrayList<>();
        ArrayList<Producto> productos = arrayProducto.obtenerProductos();
        for (Producto producto : productos) {
            if (producto.getStockActual() < producto.getStockMinimo()) {
                datos.add(new Object[]{producto.getCodigoProducto(), producto.getNombre(), producto.getStockActual(),
                        producto.getStockMinimo()});
            }
        }
        return datos;
    }
}
