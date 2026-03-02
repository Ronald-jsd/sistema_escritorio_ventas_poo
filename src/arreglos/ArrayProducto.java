package arreglos;

import clases.Producto;

import java.io.*;
import java.util.ArrayList;

public class ArrayProducto {

    private ArrayList<Producto> pro;
    private String ruta = System.getProperty("user.dir");

    public ArrayProducto() {
        pro = new ArrayList<Producto>();
        cargarProductos();
    }

    public void adicionar(Producto x) {
        pro.add(x);
        grabarProductos();
    }

    public int tamanio() {
        return pro.size();
    }

    public Producto obtener(int i) {
        return pro.get(i);
    }

    public Producto buscar(int codigo) {
        Producto x;
        for (int i = 0; i < tamanio(); i++) {
            x = obtener(i);
            if (x.getCodigoProducto() == codigo)
                return x;
        }
        return null;
    }

    public Producto buscar(String nombre) {
        Producto x;
        for (int i = 0; i < tamanio(); i++) {
            x = obtener(i);
            if (x.getNombre().equals(nombre))
                return x;
        }
        return null;
    }

    public void eliminar(Producto x) {
        pro.remove(x);
        grabarProductos();
    }

    public void actualizarArchivo() {
        grabarProductos();
    }

    private void grabarProductos() {
        try {
            PrintWriter pw;
            String linea;
            Producto x;
            pw = new PrintWriter(new FileWriter("%s/src/datos/productos.txt".formatted(ruta)));
            for (int i = 0; i < tamanio(); i++) {
                x = obtener(i);
                linea = x.getCodigoProducto() + ";" +
                        x.getNombre() + ";" +
                        x.getPrecio() + ";" +
                        x.getStockActual() + ";" +
                        x.getStockMinimo() + ";" +
                        x.getStockMaximo();

                pw.println(linea);
            }
            pw.close();
        } catch (Exception e) {
        }
    }

    private void cargarProductos() {
        try {
            BufferedReader br;
            String linea, nombre;
            String[] s;
            int codigo, actual, minimo, maximo;
            double precio;
            br = new BufferedReader(new FileReader("%s/src/datos/productos.txt".formatted(ruta)));
            while ((linea = br.readLine()) != null) {
                s = linea.split(";");
                codigo = Integer.parseInt(s[0].trim());
                nombre = s[1].trim();
                precio = Double.parseDouble(s[2].trim());
                actual = Integer.parseInt(s[3].trim());
                minimo = Integer.parseInt(s[4].trim());
                maximo = Integer.parseInt(s[5].trim());
                adicionar(new Producto(codigo, nombre, precio, actual, minimo, maximo));
            }
            br.close();
        } catch (Exception e) {
        }
    }

    public String obtenerCorrelativo() {
        try {
            BufferedReader br;
            br = new BufferedReader(new FileReader("%s/src/datos/correlativos.txt".formatted(ruta)));
            br.readLine();
            String segundoLinea = br.readLine();
            br.close();
            return segundoLinea.trim();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void actualizarCorrelativo() {
        grabarCorrelativo();
    }

    private void grabarCorrelativo() {
        try {
            BufferedReader br;
            br = new BufferedReader(new FileReader("%s/src/datos/correlativos.txt".formatted(ruta)));
            String primerElemento = br.readLine();
            int segundoElemento = Integer.parseInt(br.readLine()) + 1;
            String tercerElemento = br.readLine();
            br.close();
            PrintWriter pw = new PrintWriter(new FileWriter(ruta + "/src/datos/correlativos.txt"));
            pw.println(primerElemento);
            pw.println(segundoElemento);
            pw.println(tercerElemento);
            pw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void actualizarStock(int codigoProducto, int cantidadVendida) {
        Producto producto = buscar(codigoProducto);
        producto.setStockActual(producto.getStockActual() - cantidadVendida);
        grabarProductos();
    }

    public Producto[] obtenerProductosCombo() {
        Producto[] productos = new Producto[pro.size()];
        for (int i = 0; i < tamanio(); i++) {
            productos[i] = obtener(i);
        }
        return productos;
    }

    public ArrayList<Producto> obtenerProductos() {
        return pro;
    }

    public int codigoCorrelativo() {
        if (tamanio() == 0)
            return -1;
        else
            return obtener(0).getCodigoProducto();
    }
}