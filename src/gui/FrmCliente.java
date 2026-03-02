package gui;

import arreglos.ArrayCliente;
import arreglos.ArrayVenta;
import clases.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmCliente extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;
    ArrayVenta av = new ArrayVenta();
    ArrayCliente ac = new ArrayCliente();
    int codigoConsultado = ac.codigoCorrelativo();
    private JLabel lblCodigo;
    private JLabel lblNombres;
    private JLabel lblApellidos;
    private JLabel lblDireccion;
    private JLabel lblTelefono;
    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtDireccion;
    private JTextField txtTelefono;
    private JLabel lblDNI;
    private JTextField txtDNI;
    private JComboBox<String> cboOperacion;
    private JButton btnOK;
    private JScrollPane scrollPane;
    private JTable tblPersona;
    private DefaultTableModel modelo;

    /**
     * Create the dialog.
     */
    public FrmCliente() {
        setResizable(false);
        setTitle("Mantenimiento | Cliente");
        setBounds(100, 100, 810, 610);
        getContentPane().setLayout(null);

        lblCodigo = new JLabel("Código");
        lblCodigo.setBounds(530, 10, 50, 23);
        getContentPane().add(lblCodigo);

        lblNombres = new JLabel("Nombres");
        lblNombres.setBounds(10, 10, 70, 23);
        getContentPane().add(lblNombres);

        lblApellidos = new JLabel("Apellidos");
        lblApellidos.setBounds(10, 35, 70, 23);
        getContentPane().add(lblApellidos);

        lblDireccion = new JLabel("Dirección");
        lblDireccion.setBounds(10, 60, 70, 23);
        getContentPane().add(lblDireccion);

        lblTelefono = new JLabel("Teléfono");
        lblTelefono.setBounds(10, 85, 70, 23);
        getContentPane().add(lblTelefono);

        txtCodigo = new JTextField("" + ac.obtenerCorrelativo());
        txtCodigo.setBounds(590, 10, 86, 23);
        getContentPane().add(txtCodigo);
        txtCodigo.setEditable(false);
        txtCodigo.setColumns(10);

        txtNombre = new JTextField();
        txtNombre.setBounds(90, 10, 251, 23);
        getContentPane().add(txtNombre);
        txtNombre.setColumns(10);

        txtApellido = new JTextField();
        txtApellido.setBounds(90, 35, 251, 23);
        getContentPane().add(txtApellido);
        txtApellido.setColumns(10);

        txtDireccion = new JTextField();
        txtDireccion.setBounds(90, 60, 251, 23);
        getContentPane().add(txtDireccion);
        txtDireccion.setColumns(10);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(90, 85, 137, 23);
        getContentPane().add(txtTelefono);
        txtTelefono.setColumns(10);

        cboOperacion = new JComboBox<String>();
        cboOperacion.addActionListener(this);
        cboOperacion.setModel(
                new DefaultComboBoxModel<String>(new String[]{"Adicionar", "Consultar", "Modificar", "Eliminar"}));
        cboOperacion.setBounds(685, 10, 99, 23);
        getContentPane().add(cboOperacion);

        btnOK = new JButton("OK");
        btnOK.addActionListener(this);
        btnOK.setBounds(240, 110, 100, 23);
        getContentPane().add(btnOK);

        scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 145, 775, 415);
        getContentPane().add(scrollPane);

        tblPersona = new JTable();
        tblPersona.setFillsViewportHeight(true);
        scrollPane.setViewportView(tblPersona);

        modelo = new DefaultTableModel();
        modelo.addColumn("CÓDIGO");
        modelo.addColumn("NOMBRES");
        modelo.addColumn("APELLIDOS");
        modelo.addColumn("DIRECCIÓN");
        modelo.addColumn("TELÉFONO");
        modelo.addColumn("DNI");

        tblPersona.setModel(modelo);

        lblDNI = new JLabel("DNI");
        lblDNI.setBounds(10, 110, 70, 23);
        getContentPane().add(lblDNI);

        txtDNI = new JTextField();
        txtDNI.setColumns(10);
        txtDNI.setBounds(90, 111, 137, 23);
        getContentPane().add(txtDNI);

        ajustarAnchoColumnas();
        listar();
    }

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    FrmCliente dialog = new FrmCliente();
                    dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                    dialog.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public void actionPerformed(ActionEvent arg0) {
        if (arg0.getSource() == btnOK) {
            actionPerformedBtnOK(arg0);
        }
        if (arg0.getSource() == cboOperacion) {
            actionPerformedCboOperacion(arg0);
        }
    }

    protected void actionPerformedCboOperacion(ActionEvent arg0) {
        int posOperacion = leerPosOperacion();
        switch (posOperacion) {
            case 0:
                if (ac.tamanio() == 0)
                    btnOK.setEnabled(true);
                txtCodigo.setEditable(false);
                txtCodigo.setText("" + ac.obtenerCorrelativo());
                txtNombre.setText("");
                txtApellido.setText("");
                txtDireccion.setText("");
                txtTelefono.setText("");
                txtDNI.setText("");
                txtNombre.requestFocus();
                habilitarEntradas(true);
                txtNombre.requestFocus();
                break;
            case 1:
                if (ac.tamanio() > 0)
                    txtCodigo.setEditable(true);
                txtCodigo.setText("" + codigoConsultado);
                habilitarEntradas(false);
                consultarPersona();
                txtCodigo.requestFocus();
                break;
            case 2:
                txtCodigo.setEditable(false);
                txtCodigo.setText("" + codigoConsultado);
                habilitarEntradas(true);
                consultarPersona();
                txtNombre.requestFocus();
                txtDNI.setEditable(false);
                break;
            case 3:
                txtCodigo.setEditable(false);
                txtCodigo.setText("" + codigoConsultado);

                habilitarEntradas(false);
                consultarPersona();
        }
    }

    protected void actionPerformedBtnOK(ActionEvent arg0) {
        int posOperacion = leerPosOperacion();
        switch (posOperacion) {
            case 0:
                adicionarPersona();
                break;
            case 1:
                consultarPersona();
                break;
            case 2:
                modificarPersona();
                break;
            case 3:
                eliminarPersona();
                break;
        }
    }

    void ajustarAnchoColumnas() {
        TableColumnModel tcm = tblPersona.getColumnModel();
        tcm.getColumn(0).setPreferredWidth(anchoColumna(8));
        tcm.getColumn(1).setPreferredWidth(anchoColumna(18));
        tcm.getColumn(2).setPreferredWidth(anchoColumna(18));
        tcm.getColumn(3).setPreferredWidth(anchoColumna(18));
        tcm.getColumn(4).setPreferredWidth(anchoColumna(15));
        tcm.getColumn(5).setPreferredWidth(anchoColumna(10));

    }

    void listar() {
        Cliente x;
        modelo.setRowCount(0);
        for (int i = 0; i < ac.tamanio(); i++) {
            x = ac.obtener(i);
            Object[] fila = {
                    x.getCodigoCliente(), x.getNombres(),
                    x.getApellidos(), x.getDireccion(),
                    x.getTelefono(), x.getDni(),
            };
            modelo.addRow(fila);
        }
    }

    void adicionarPersona() {
        int codigo = leerCodigo();
        String nombres = leerNombre();
        String apellidos = leerApellido();
        String direccion = leerDireccion();
        String telefono = leerTelefono();
        String dni = leerDni();

        boolean dniValido = dni.matches("\\d+");
        boolean telValido = telefono.matches("\\d+");

        if (nombres.length() == 0) {
            error("Ingrese los Nombres", txtNombre);
            return;
        }

        if (apellidos.length() == 0) {
            error("Ingrese los Apellidos", txtApellido);
            return;
        }

        if (direccion.length() == 0) {
            error("Ingrese la Dirección del Cliente", txtDireccion);
            return;
        }

        if (!telValido) {
            error("Ingrese un número de teléfono correcto", txtTelefono);
            return;
        }

        if (!dniValido || dni.length() != 8) {

            error("Ingrese DNI correcto; debe ser de 8 números", txtDNI);
            return;
        }

        if (ac.buscar(dni) == null) {
            Cliente nuevo = new Cliente(codigo, nombres, apellidos, direccion, telefono, dni);
            ac.adicionar(nuevo);
            listar();
            txtCodigo.setText("" + ac.obtenerCorrelativo());
            txtNombre.setText("");
            txtApellido.setText("");
            txtDireccion.setText("");
            txtTelefono.setText("");
            txtDNI.setText("");
            txtNombre.requestFocus();
        } else {
            error("El DNI " + dni + " ya existe", txtDNI);
            return;
        }

        ac.actualizarCorrelativo();
        txtCodigo.setText(ac.obtenerCorrelativo());
        JOptionPane.showMessageDialog(this, "Registrado correctamente");
    }

    void consultarPersona() {
        if (ac.tamanio() == 0) {
            btnOK.setEnabled(false);
            habilitarEntradas(false);
            mensaje("No existen clientes");
        } else
            try {
                Cliente x = ac.buscar(leerCodigo());
                if (x != null) {
                    codigoConsultado = x.getCodigoCliente();
                    txtNombre.setText(x.getNombres());
                    txtApellido.setText(x.getApellidos());
                    txtDireccion.setText(x.getDireccion());
                    txtTelefono.setText(x.getTelefono());
                    txtDNI.setText(x.getDni());
                    txtCodigo.requestFocus();
                } else
                    error("El Código " + leerCodigo() + " no existe", txtCodigo);
            } catch (Exception e) {
                error("Ingrese Código a consultar", txtCodigo);
            }
    }

    void modificarPersona() {
        Cliente x = ac.buscar(codigoConsultado);
        String nombres = leerNombre();
        String apellidos = leerApellido();
        String direccion = leerDireccion();
        String telefono = leerTelefono();
        String dni = leerDni();

        boolean telValido = telefono.matches("\\d+");

        if (nombres.length() == 0) {
            error("Ingrese Nombres correctos", txtNombre);
            return;
        }

        if (apellidos.length() == 0) {
            error("Ingrese Apellidos correctos", txtApellido);
            return;
        }

        if (direccion.length() == 0) {
            error("Ingrese la dirección correcta", txtDireccion);
            return;
        }

        if (!telValido) {
            error("Ingrese el número de teléfono correcto", txtTelefono);
            return;
        }

        x.setNombres(nombres);
        x.setApellidos(apellidos);
        x.setTelefono(telefono);
        x.setDireccion(direccion);
        x.setDni(dni);
        ac.actualizarArchivo();
        listar();
        JOptionPane.showMessageDialog(this, "Actualizado correctamente");

    }

    void eliminarPersona() {
        int ok = confirmar("¿Desea eliminar el registro?");
        if (ok == 0) {
            if (av.clienteVentaAsociada(codigoConsultado)) {
                mensaje("No se puede eliminar el usuario, esta asociado a una venta");
                return;
            }
            Cliente x = ac.buscar(codigoConsultado);
            ac.eliminar(x);
            listar();
            if (ac.tamanio() > 0) {
                codigoConsultado = ac.obtener(0).getCodigoCliente();
                txtCodigo.setText("" + codigoConsultado);
                consultarPersona();
            } else {
                codigoConsultado = Integer.parseInt(ac.obtenerCorrelativo());
                cboOperacion.setSelectedIndex(0);
            }
            JOptionPane.showMessageDialog(this, "Eliminado correctamente");
        }

    }

    void habilitarEntradas(boolean sino) {
        txtNombre.setEditable(sino);
        txtApellido.setEditable(sino);
        if (leerPosOperacion() == 2)
            txtDNI.setEditable(false);

        else
            txtDNI.setEditable(sino);
        txtNombre.setEditable(sino);
        txtApellido.setEditable(sino);
        txtDireccion.setEditable(sino);
        txtTelefono.setEditable(sino);

    }

    void mensaje(String s) {
        JOptionPane.showMessageDialog(this, s, "Información", 0);
    }

    void error(String s, JTextField txt) {
        mensaje(s);
        txt.setText("");
        txt.requestFocus();
    }

    int leerCodigo() {
        return Integer.parseInt(txtCodigo.getText().trim());
    }

    String leerNombre() {
        return txtNombre.getText().trim();
    }

    String leerApellido() {
        return txtApellido.getText().trim();
    }

    String leerDireccion() {
        return txtDireccion.getText().trim();
    }

    String leerTelefono() {
        return txtTelefono.getText().trim();
    }

    String leerDni() {
        return txtDNI.getText().trim();
    }

    int leerPosOperacion() {
        return cboOperacion.getSelectedIndex();
    }

    int anchoColumna(int porcentaje) {
        return porcentaje * scrollPane.getWidth() / 100;
    }

    double ajustar(double numero) {
        return (int) (numero * 10) / 10.0;
    }

    int confirmar(String s) {
        return JOptionPane.showConfirmDialog(this, s, "Alerta", 0, 1, null);
    }
}
