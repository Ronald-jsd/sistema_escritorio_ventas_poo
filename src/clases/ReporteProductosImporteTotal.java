package clases;

import arreglos.ArrayProducto;
import arreglos.ArrayVenta;
import utils.Utils;

import java.util.ArrayList;

public class ReporteProductosImporteTotal extends Reporte {
    private final ArrayProducto arrayProducto;
    private final ArrayVenta arrayVenta;

    public ReporteProductosImporteTotal(ArrayProducto arrayProducto, ArrayVenta arrayVenta) {
        this.arrayProducto = arrayProducto;
        this.arrayVenta = arrayVenta;
    }

    @Override
    public ArrayList<Object[]> obtenerDatos() {
        ArrayList<Object[]> datos = new ArrayList<>();
        ArrayList<Producto> productos = arrayProducto.obtenerProductos();

        productos.stream()
                .map(p -> {
                    double importeTotal =
                            arrayVenta.obtenerImporteTotal(p.getCodigoProducto());

                    return new Object[]{
                            p.getCodigoProducto(),
                            p.getNombre(),
                            Utils.formatear2Decimales(importeTotal)
                    };
                }).forEach(datos::add);

        return datos;
    }
}