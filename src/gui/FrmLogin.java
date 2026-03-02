package gui;

import arreglos.ArrayUsuarios;
import clases.Usuario;
import org.mindrot.jbcrypt.BCrypt;

import javax.swing.*;
import java.awt.*;

public class FrmLogin extends JFrame {

    private final JTextField txtUsuario;
    private final JPasswordField txtPassword;
    private final ArrayUsuarios arrayUsuarios;
    private final JLabel lblImagen;
    private final Timer sliderTimer;
    private int index = 0;

    private final String[] imagenes = {
            "/img/slide1.jpg",
            "/img/slide2.jpg",
            "/img/slide3.jpg"
    };

    public FrmLogin() {

        arrayUsuarios = new ArrayUsuarios();
        setTitle("Flota Estelar Store | Login");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        JPanel panelImagen = new JPanel(new BorderLayout());
        panelImagen.setPreferredSize(new Dimension(560, 500));

        lblImagen = new JLabel();
        lblImagen.setHorizontalAlignment(SwingConstants.CENTER);
        panelImagen.add(lblImagen, BorderLayout.CENTER);

        cambiarImagen();

        sliderTimer = new Timer(6000, e -> cambiarImagen());
        sliderTimer.start();

        JPanel panelLogin = new JPanel(new GridBagLayout());
        panelLogin.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel("INICIAR SESIÓN");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel lblUsuario = new JLabel("Usuario");
        txtUsuario = new JTextField(15);

        JLabel lblPassword = new JLabel("Contraseña");
        txtPassword = new JPasswordField(15);

        JButton btnLogin = new JButton("INGRESAR");
        btnLogin.setBackground(new Color(0, 120, 215));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 14));

        gbc.gridx = 0;
        gbc.gridy = 0;
        panelLogin.add(lblTitulo, gbc);

        gbc.gridy++;
        panelLogin.add(lblUsuario, gbc);

        gbc.gridy++;
        panelLogin.add(txtUsuario, gbc);

        gbc.gridy++;
        panelLogin.add(lblPassword, gbc);

        gbc.gridy++;
        panelLogin.add(txtPassword, gbc);

        gbc.gridy++;
        panelLogin.add(btnLogin, gbc);

        btnLogin.addActionListener(e -> validarLogin());

        add(panelImagen, BorderLayout.WEST);
        add(panelLogin, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmLogin().setVisible(true));
    }

    private void cambiarImagen() {
        ImageIcon icon = new ImageIcon(getClass().getResource(imagenes[index]));
        Image img = icon.getImage()
                .getScaledInstance(560, 500, Image.SCALE_FAST);
        lblImagen.setIcon(new ImageIcon(img));
        index = (index + 1) % imagenes.length;
    }

    private void validarLogin() {
        String usuario = txtUsuario.getText();
        String passwordIngresado = new String(txtPassword.getPassword());
        Usuario usuarioEncontrado = arrayUsuarios.buscar(usuario);

        if (usuarioEncontrado == null) {
            mensajeError("Usuario no existe");
            return;
        }
        String contrasenaUsuarioBD = usuarioEncontrado.getContrasena();
        boolean ok = BCrypt.checkpw(passwordIngresado, contrasenaUsuarioBD);

        if (ok) {
            mensaje("Bienvenido " + usuario);
            new Menu().setVisible(true);
            dispose();
        } else {
            mensajeError("Usuario o contraseña incorrectos");
        }
    }

    void mensaje(String mensaje) {
        JOptionPane.showMessageDialog(
                this,
                mensaje
        );
    }

    void mensajeError(String mensajeError) {
        JOptionPane.showMessageDialog(
                this,
                mensajeError,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}
