package clases;

public class Usuario {

    private int codigoUsuario;

    private String usuario;
    private  String contrasena;

    public Usuario(int codigoUsuario, String usuario, String contrasena) {
        this.codigoUsuario = codigoUsuario;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public int getCodigoUsuario() {
        return codigoUsuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getContrasena() {
        return contrasena;
    }


}
