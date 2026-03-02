package gui;

import arreglos.ArrayProducto;
import arreglos.ArrayVenta;
import clases.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmProducto extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;
    ArrayVenta av = new ArrayVenta();
    ArrayProducto ap = new ArrayProducto();
    int codigoConsultado = ap.codigoCorrelativo();
    private JLabel lblCodigo;
    private JLabel lblNombre;
    private JLabel lblPrecio;
    private JLabel lblActual;
    private JLabel lblMinimo;
    private JTextField txtCodigo;
    private JTextField txtNombre;
    private JLabel lblMaximo;
    private JComboBox<String> cboOperacion;
    private JButton btnOK;
    private JScrollPane scrollPane;
    private JTable tblPersona;
    private DefaultTableModel modelo;
    private JFormattedTextField txtPrecio;
    private JFormattedTextField txtActual;
    private JFormattedTextField txtMinimo;
    private JFormattedTextField txtMaximo;

    /**
     * Create the dialog.
     */
    public FrmProducto() {
        setResizable(false);
        setTitle("Mantenimiento | Producto");
        setBounds(100, 100, 810, 610);
        getContentPane().setLayout(null);

        lblCodigo = new JLabel("Código");
        lblCodigo.setBounds(530, 10, 50, 23);
        getContentPane().add(lblCodigo);

        lblNombre = new JLabel("Nombre");
        lblNombre.setBounds(10, 10, 70, 23);
        getContentPane().add(lblNombre);

        lblPrecio = new JLabel("Precio");
        lblPrecio.setBounds(10, 35, 70, 23);
        getContentPane().add(lblPrecio);

        lblActual = new JLabel("Stock Actual");
        lblActual.setBounds(10, 60, 83, 23);
        getContentPane().add(lblActual);

        lblMinimo = new JLabel("Stock Minímo");
        lblMinimo.setBounds(10, 85, 83, 23);
        getContentPane().add(lblMinimo);

        txtCodigo = new JTextField(ap.obtenerCorrelativo());
        txtCodigo.setBounds(590, 10, 86, 23);
        getContentPane().add(txtCodigo);
        txtCodigo.setEditable(false);
        txtCodigo.setColumns(10);

        txtNombre = new JTextField();
        txtNombre.setBounds(103, 10, 251, 23);
        getContentPane().add(txtNombre);
        txtNombre.setColumns(10);

        cboOperacion = new JComboBox<String>();
        cboOperacion.addActionListener(this);
        cboOperacion.setModel(
                new DefaultComboBoxModel<String>(new String[]{
                        "Adicionar", "Consultar", "Modificar", "Eliminar"
                })
        );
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
        modelo.addColumn("NOMBRE");
        modelo.addColumn("PRECIO");
        modelo.addColumn("STOCK ACTUAL");
        modelo.addColumn("STOCK MÍNIMO");
        modelo.addColumn("STOCK MÁXIMO");

        tblPersona.setModel(modelo);

        lblMaximo = new JLabel("Stock Máximo");
        lblMaximo.setBounds(10, 110, 83, 23);
        getContentPane().add(lblMaximo);

        txtPrecio = new JFormattedTextField();
        txtPrecio.setBounds(103, 35, 106, 22);
        getContentPane().add(txtPrecio);

        txtActual = new JFormattedTextField();
        txtActual.setBounds(103, 61, 106, 22);
        getContentPane().add(txtActual);

        txtMinimo = new JFormattedTextField();
        txtMinimo.setBounds(103, 86, 106, 22);
        getContentPane().add(txtMinimo);

        txtMaximo = new JFormattedTextField();
        txtMaximo.setBounds(103, 111, 106, 22);
        getContentPane().add(txtMaximo);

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
                    FrmProducto dialog = new FrmProducto();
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
                if (ap.tamanio() == 0)
                    btnOK.setEnabled(true);
                txtCodigo.setEditable(false);
                txtCodigo.setText("" + ap.obtenerCorrelativo());
                txtNombre.setText("");
                txtPrecio.setText("");
                txtActual.setText("");
                txtMinimo.setText("");
                txtMaximo.setText("");
                txtNombre.requestFocus();
                habilitarEntradas(true);
                txtNombre.requestFocus();
                break;
            case 1:
                if (ap.tamanio() > 0)
                    txtCodigo.setEditable(true);
                txtCodigo.setText("" + codigoConsultado);
                habilitarEntradas(false);
                consultarProducto();
                txtCodigo.requestFocus();
                break;
            case 2:
                txtCodigo.setEditable(false);
                txtCodigo.setText("" + codigoConsultado);
                habilitarEntradas(true);
                consultarProducto();
                txtNombre.requestFocus();
                break;
            case 3:
                txtCodigo.setEditable(false);
                txtCodigo.setText("" + codigoConsultado);
                habilitarEntradas(false);
                consultarProducto();
        }
    }

    protected void actionPerformedBtnOK(ActionEvent arg0) {
        int posOperacion = leerPosOperacion();
        switch (posOperacion) {
            case 0:
                adicionarProducto();
                break;
            case 1:
                consultarProducto();
                break;
            case 2:
                modificarProducto();
                break;
            case 3:
                eliminarProducto();
                break;
        }
    }

    void ajustarAnchoColumnas() {
        TableColumnModel tcm = tblPersona.getColumnModel();
        tcm.getColumn(0).setPreferredWidth(anchoColumna(8)); // cod
        tcm.getColumn(1).setPreferredWidth(anchoColumna(18)); // nom
        tcm.getColumn(2).setPreferredWidth(anchoColumna(15)); // pre
        tcm.getColumn(3).setPreferredWidth(anchoColumna(10)); // dir
        tcm.getColumn(4).setPreferredWidth(anchoColumna(10)); // tel
        tcm.getColumn(5).setPreferredWidth(anchoColumna(10)); // dni

    }

    void listar() {
        Producto x;
        modelo.setRowCount(0);
        for (int i = 0; i < ap.tamanio(); i++) {
            x = ap.obtener(i);
            Object[] fila = {
                    x.getCodigoProducto(), x.getNombre(),
                    x.getPrecio(), x.getStockActual(),
                    x.getStockMinimo(), x.getStockMaximo(),
            };
            modelo.addRow(fila);
        }
    }

    void adicionarProducto() {

        int codigo = leerCodigo();
        String nombre = leerNombre();

        if (nombre.length() == 0) {
            error("Ingrese el Nombre del Producto", txtNombre);
            return;
        }

        try {
            leerPrecio();
        } catch (Exception e) {
            error("Ingrese un Precio válido", txtPrecio);
            return;
        }

        try {
            leerActual();
        } catch (Exception e) {
            error("Ingrese un valor válido para el Stock actual", txtActual);
            return;
        }

        try {
            leerMinimo();
        } catch (Exception e) {
            error("Ingrese un valor válido para el Stock Mínimo", txtMinimo);
            return;
        }

        try {
            leerMaximo();
        } catch (Exception e) {
            error("Ingrese un valor  válido para el Stock Máximo", txtMaximo);
            return;
        }

        if (ap.buscar(nombre) == null) {
            Producto nuevo = new Producto(codigo, nombre, leerPrecio(), leerActual(), leerMinimo(), leerMaximo());
            ap.adicionar(nuevo);
            listar();
            txtCodigo.setText("" + ap.obtenerCorrelativo());
            txtNombre.setText("");
            txtPrecio.setText("");
            txtActual.setText("");
            txtMinimo.setText("");
            txtMaximo.setText("");
            txtNombre.requestFocus();
        } else {
            error("El Producto " + nombre + " ya existe", txtNombre);
            return;
        }
        ap.actualizarCorrelativo();
        txtCodigo.setText(ap.obtenerCorrelativo());
        JOptionPane.showMessageDialog(this, "Registrado correctamente");
    }

    void consultarProducto() {
        if (ap.tamanio() == 0) {
            btnOK.setEnabled(false);
            habilitarEntradas(false);
            mensaje("No existen productos");
        } else
            try {
                Producto x = ap.buscar(leerCodigo());
                if (x != null) {
                    codigoConsultado = x.getCodigoProducto();
                    txtNombre.setText(x.getNombre());
                    txtPrecio.setText("" + x.getPrecio());
                    txtActual.setText("" + x.getStockActual());
                    txtMinimo.setText("" + x.getStockMinimo());
                    txtMaximo.setText("" + x.getStockMaximo());
                    txtCodigo.requestFocus();
                } else
                    error("El Código " + leerCodigo() + " no existe", txtCodigo);
            } catch (Exception e) {
                error("Ingrese Código a consultar", txtCodigo);
            }
    }

    void modificarProducto() {
        Producto x = ap.buscar(codigoConsultado);
        String nombre = leerNombre();

        if (nombre.length() == 0) {
            error("Ingrese el Nombre del Producto", txtNombre);
            return;
        }

        try {
            leerPrecio();
        } catch (Exception e) {
            error("Ingrese un Precio válido", txtPrecio);
            return;
        }

        try {
            leerActual();
        } catch (Exception e) {
            error("Ingrese un valor válido para el Stock actual", txtActual);
            return;
        }

        try {
            leerMinimo();
        } catch (Exception e) {
            error("Ingrese un valor válido para el Stock Mínimo", txtMinimo);
            return;
        }

        try {
            leerMaximo();
        } catch (Exception e) {
            error("Ingrese un valor  válido para el Stock Máximo", txtMaximo);
            return;
        }

        x.setNombre(nombre);
        x.setPrecio(leerPrecio());
        x.setStockActual(leerActual());
        x.setStockMinimo(leerMinimo());
        x.setStockMaximo(leerMaximo());
        listar();
        JOptionPane.showMessageDialog(
                this,
                "Actualizado correctamente");

    }

    void eliminarProducto() {
        int ok = confirmar("¿Desea eliminar el registro?");
        if (ok == 0) {
            if (av.productoVentaAsociada(codigoConsultado)) {
                mensaje("No se puede eliminar el producto, esta asociado a una venta");
                return;
            }

            Producto x = ap.buscar(codigoConsultado);
            ap.eliminar(x);
            listar();
            if (ap.tamanio() > 0) {
                codigoConsultado = ap.obtener(0).getCodigoProducto();
                txtCodigo.setText("" + codigoConsultado);
                consultarProducto();
            } else {
                codigoConsultado = Integer.parseInt(ap.obtenerCorrelativo());
                cboOperacion.setSelectedIndex(0);
            }
            JOptionPane.showMessageDialog(
                    this,
                    "Eliminado correctamente"
            );
        }

    }

    void habilitarEntradas(boolean sino) {
        txtNombre.setEditable(sino);

        if (leerPosOperacion() == 2)

            txtNombre.setEditable(sino);
        txtPrecio.setEditable(sino);
        txtActual.setEditable(sino);
        txtMinimo.setEditable(sino);
        txtMaximo.setEditable(sino);
    }

    void mensaje(String s) {
        JOptionPane.showMessageDialog(
                this,
                s,
                "Información",
                0);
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

    double leerPrecio() {
        return Double.parseDouble(txtPrecio.getText().trim());
    }

    int leerActual() {
        return Integer.parseInt(txtActual.getText().trim());
    }

    int leerMinimo() {
        return Integer.parseInt(txtMinimo.getText().trim());
    }

    int leerMaximo() {
        return Integer.parseInt(txtMaximo.getText().trim());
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