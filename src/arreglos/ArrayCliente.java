package arreglos;

import clases.Cliente;

import java.io.*;
import java.util.ArrayList;

public class ArrayCliente {

    private ArrayList<Cliente> cli;
    private String ruta = System.getProperty("user.dir");

    public ArrayCliente() {
        cli = new ArrayList<Cliente>();
        cargarClientes();
    }

    public void adicionar(Cliente x) {
        cli.add(x);
        grabarClientes();
    }

    public int tamanio() {
        return cli.size();
    }

    public Cliente obtener(int i) {
        return cli.get(i);
    }

    public Cliente buscar(int codigo) {
        Cliente x;
        for (int i = 0; i < tamanio(); i++) {
            x = obtener(i);
            if (x.getCodigoCliente() == codigo)
                return x;
        }
        return null;
    }

    public Cliente buscar(String dni) {
        Cliente x;
        for (int i = 0; i < tamanio(); i++) {
            x = obtener(i);
            if (x.getDni().equals(dni))
                return x;
        }
        return null;
    }

    public void eliminar(Cliente x) {
        cli.remove(x);
        grabarClientes();
    }

    public void actualizarArchivo() {
        grabarClientes();
    }

    private void grabarClientes() {
        try {
            PrintWriter pw;
            String linea;
            Cliente x;
            pw = new PrintWriter(new FileWriter("%s/src/datos/clientes.txt".formatted(ruta)));
            for (int i = 0; i < tamanio(); i++) {
                x = obtener(i);
                linea = x.getCodigoCliente() + ";" +
                        x.getNombres() + ";" +
                        x.getApellidos() + ";" +
                        x.getDireccion() + ";" +
                        x.getTelefono() + ";" +
                        x.getDni();

                pw.println(linea);
            }
            pw.close();
        } catch (Exception e) {
        }
    }

    private void cargarClientes() {
        try {
            BufferedReader br;
            String linea, nombres, apellidos, dni, direccion, telefono;
            String[] s;
            int codigo;
            br = new BufferedReader(new FileReader("%s/src/datos/clientes.txt".formatted(ruta)));
            while ((linea = br.readLine()) != null) {
                s = linea.split(";");
                codigo = Integer.parseInt(s[0].trim());
                nombres = s[1].trim();
                apellidos = s[2].trim();
                direccion = s[3].trim();
                telefono = s[4].trim();
                dni = s[5].trim();
                adicionar(new Cliente(codigo, nombres, apellidos, direccion, telefono, dni));
            }
            br.close();
        } catch (Exception e) {
        }
    }

    public String obtenerCorrelativo() {
        try {
            BufferedReader br;
            br = new BufferedReader(new FileReader("%s/src/datos/correlativos.txt".formatted(ruta)));
            String primeraLinea = br.readLine();
            br.close();
            return primeraLinea.trim();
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
            int primerElemento = Integer.parseInt(br.readLine()) + 1;
            String segundoElemento = br.readLine();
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

    public int codigoCorrelativo() {
        if (tamanio() == 0)
            return -1;
        else
            return obtener(0).getCodigoCliente();
    }
}