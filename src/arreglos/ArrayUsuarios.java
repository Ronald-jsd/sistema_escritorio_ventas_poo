package arreglos;

import clases.Usuario;

import java.io.*;
import java.util.ArrayList;

public class ArrayUsuarios {


    private ArrayList<Usuario> usuarios;
    private String ruta = System.getProperty("user.dir");

    public ArrayUsuarios() {
        usuarios = new ArrayList<Usuario>();
        cargarUsuarios();
    }

    public void adicionar(Usuario x) {
        usuarios.add(x);
        grabarUsuarios();
    }

    public int tamanio() {
        return usuarios.size();
    }

    public Usuario obtener(int i) {
        return usuarios.get(i);
    }

    public Usuario buscar(String nombre) {
        Usuario x;
        for (int i = 0; i < tamanio(); i++) {
            x = obtener(i);
            if (x.getUsuario().equals(nombre))
                return x;
        }
        return null;
    }

    public void eliminar(Usuario x) {
        usuarios.remove(x);
        grabarUsuarios();
    }

    public void actualizarArchivo() {
        grabarUsuarios();
    }

    private void grabarUsuarios() {
        try {
            PrintWriter pw;
            String linea;
            Usuario x;
            pw = new PrintWriter(new FileWriter("%s/src/datos/usuarios.txt".formatted(ruta)));
            for (int i = 0; i < tamanio(); i++) {
                x = obtener(i);
                linea = x.getCodigoUsuario() + ";" +
                        x.getUsuario() + ";" +
                        x.getContrasena();
                pw.println(linea);
            }
            pw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void cargarUsuarios() {
        try {
            BufferedReader br;
            String linea;
            String[] s;
            String nombreUsuario, contrasenaUsuario;
            br = new BufferedReader(new FileReader("%s/src/datos/usuarios.txt".formatted(ruta)));
            while ((linea = br.readLine()) != null) {
                s = linea.split(";");
                int codigoUsuario = Integer.parseInt(s[0].trim());
                nombreUsuario = s[1].trim();
                contrasenaUsuario = s[2].trim();

                adicionar(new Usuario(codigoUsuario, nombreUsuario, contrasenaUsuario));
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
            br.readLine();
            String cuartaLinea = br.readLine();
            br.close();
            return cuartaLinea.trim();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private void grabarCorrelativo() {
        try {
            BufferedReader br;
            br = new BufferedReader(new FileReader("%s/src/datos/correlativos.txt".formatted(ruta)));
            String primerElemento = br.readLine();
            String segundoElemento = br.readLine();
            String tercerElemento = br.readLine();
            int CuartoElemento = Integer.parseInt(br.readLine()) + 1;
            br.close();

            PrintWriter pw = new PrintWriter(new FileWriter(ruta + "/src/datos/correlativos.txt"));
            pw.println(primerElemento);
            pw.println(segundoElemento);
            pw.println(tercerElemento);
            pw.println(CuartoElemento);
            pw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Usuario> obtenerUsuarios() {
        return usuarios;
    }

}
