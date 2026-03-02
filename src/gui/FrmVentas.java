package gui;

import arreglos.ArrayCliente;
import arreglos.ArrayProducto;
import arreglos.ArrayVenta;
import clases.Cliente;
import clases.Producto;
import clases.Venta;
import utils.Utils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FrmVentas extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;
    ArrayVenta arregloVenta = new ArrayVenta();
    ArrayCliente arregloCliente = new ArrayCliente();
    ArrayProducto arregloProducto = new ArrayProducto();
    Producto producto;
    private JLabel lblCodigoVenta;
    private JLabel lblCodigoCliente;
    private JLabel lblCodigoProducto;
    private JLabel lblCantidad;
    private JLabel lblPrecio;
    private JTextField txtCodigoVenta;
    private JTextField txtCliente;
    private JComboBox<Producto> cboProductos;
    private JTextField txtCantidad;
    private JTextField txtPrecio;
    private JButton btnGenerarVenta;
    private JButton btnNuevaVenta;
    private JTextArea txtArea;

    public FrmVentas() {
        setResizable(false);
        setTitle("Venta");
        setBounds(100, 100, 810, 610);
        getContentPane().setLayout(null);

        lblCodigoCliente = new JLabel("Cliente");
        lblCodigoCliente.setBounds(10, 10, 104, 23);
        getContentPane().add(lblCodigoCliente);

        lblCodigoProducto = new JLabel("Producto");
        lblCodigoProducto.setBounds(10, 35, 104, 23);
        getContentPane().add(lblCodigoProducto);

        lblCantidad = new JLabel("Cantidad");
        lblCantidad.setBounds(10, 60, 104, 23);
        getContentPane().add(lblCantidad);

        lblPrecio = new JLabel("Precio Unitario");
        lblPrecio.setBounds(10, 85, 104, 23);
        getContentPane().add(lblPrecio);

        txtCliente = new JTextField();
        txtCliente.setBounds(124, 10, 220, 23);
        getContentPane().add(txtCliente);

        cboProductos = new JComboBox<Producto>();
        cboProductos.setBounds(124, 35, 220, 22);
        cboProductos.addActionListener(this);
        cboProductos.setModel(new DefaultComboBoxModel<Producto>(arregloProducto.obtenerProductosCombo()));
        getContentPane().add(cboProductos);

        txtCantidad = new JTextField();
        txtCantidad.setBounds(124, 60, 220, 22);
        getContentPane().add(txtCantidad);

        txtPrecio = new JTextField();
        txtPrecio.setDisabledTextColor(Color.BLACK);
        txtPrecio.setEnabled(false);
        txtPrecio.setEditable(false);
        txtPrecio.setHorizontalAlignment(SwingConstants.RIGHT);
        txtPrecio.setBounds(124, 85, 220, 22);
        getContentPane().add(txtPrecio);

        lblCodigoVenta = new JLabel("Código Venta");
        lblCodigoVenta.setBounds(602, 10, 86, 23);
        getContentPane().add(lblCodigoVenta);

        txtCodigoVenta = new JTextField();
        txtCodigoVenta.setHorizontalAlignment(SwingConstants.RIGHT);
        txtCodigoVenta.setBounds(698, 10, 86, 23);
        txtCodigoVenta.setEditable(false);
        getContentPane().add(txtCodigoVenta);

        btnGenerarVenta = new JButton("Generar venta");
        btnGenerarVenta.addActionListener(this);
        btnGenerarVenta.setVisible(true);
        btnGenerarVenta.setBounds(602, 85, 182, 23);
        getContentPane().add(btnGenerarVenta);

        txtArea = new JTextArea();
        txtArea.setBounds(10, 119, 774, 441);
        getContentPane().add(txtArea);

        btnNuevaVenta = new JButton("Nueva venta");
        btnNuevaVenta.addActionListener(this);
        btnNuevaVenta.setVisible(false);
        btnNuevaVenta.setBounds(602, 85, 182, 23);
        getContentPane().add(btnNuevaVenta);

        actualizarCorrelativo();
        valorProducto();
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    FrmVentas dialog = new FrmVentas();
                    dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                    dialog.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void actualizarCorrelativo() {
        txtCodigoVenta.setText(arregloVenta.obtenerCorrelativo());
    }

    private void valorProducto() {
        actionPerformedCboProductos();
    }

    public void actionPerformed(ActionEvent arg0) {
        if (arg0.getSource() == cboProductos) {
            actionPerformedCboProductos();
        }
        if (arg0.getSource() == btnGenerarVenta) {
            actionPerformedBtnGuardar();
        }
        if (arg0.getSource() == btnNuevaVenta) {
            activarNuevaVenta(false);
            limpiar();
        }
    }

    private void actionPerformedCboProductos() {
        int indexProduct = cboProductos.getSelectedIndex();
        if (indexProduct != -1) {
            producto = arregloProducto.obtener(indexProduct);
            txtPrecio.setText("" + producto.getPrecio());
        }
    }

    private void actionPerformedBtnGuardar() {
        String codVentaTxt = leerTextFieldString(txtCodigoVenta);
        String codClienteTxt = leerTextFieldString(txtCliente);
        String cantidadTxt = leerTextFieldString(txtCantidad);

        if (codClienteTxt.isEmpty() || cantidadTxt.isEmpty()) {
            mensaje("Complete los espacios en blanco para guardar");
            return;
        }

        if (producto == null) {
            mensaje("Seleccione un producto");
            return;
        }

        int codVenta, codCliente, cantidad;
        codVenta = Integer.parseInt(codVentaTxt);

        try {
            codCliente = Integer.parseInt(codClienteTxt);
            cantidad = Integer.parseInt(cantidadTxt);
        } catch (NumberFormatException e) {
            mensaje("Código de cliente, cantidad deben ser valores numéricos");
            return;
        }

        Cliente cliente = arregloCliente.buscar(codCliente);
        if (cliente == null) {
            mensaje("El cliente no existe");
            return;
        }

        if (cantidad > producto.getStockActual()) {
            mensaje("La cantidad supera al stock actual (%s)".formatted(producto.getStockActual()));
            return;
        }

        System.out.print(producto.getPrecio() * (1 - Venta.getIgv()));
        Venta venta = new Venta(codVenta, codCliente, producto.getCodigoProducto(), cantidad,
                producto.getPrecio() * 100 / (100 + Venta.getIgv()), Utils.obtenerFechaActual());
        arregloVenta.adicionar(venta);
        arregloVenta.actualizarCorrelativo();
        arregloProducto.actualizarStock(producto.getCodigoProducto(), cantidad);
        actualizarCorrelativo();
        imprimirBoleta(venta, cliente, producto);
        activarNuevaVenta(true);
    }

    private void imprimirBoleta(Venta venta, Cliente cliente, Producto producto) {
        imprimir("Boleta de venta");
        imprimir("Código del cliente: %s".formatted(cliente.getCodigoCliente()));
        imprimir("Cliente: %s %s".formatted(cliente.getNombres(), cliente.getApellidos()));
        imprimir("Código producto:  %s".formatted(producto.getCodigoProducto()));
        imprimir("Nombre producto:  %s".formatted(producto.getNombre()));
        imprimir("Cantidad:  %s".formatted(venta.getCantidad()));
        imprimir("Precio unitario:   %s".formatted(producto.getPrecio()));
        imprimir("Importe subtotal:  %.2f".formatted(venta.obtenerSubtotal()));
        imprimir("Importe IGV:       %.2f".formatted(venta.obtenerIGV()));
        imprimir("Importe total:     %.2f".formatted(venta.obtenerTotal()));
    }

    private void activarNuevaVenta(boolean activar) {
        btnGenerarVenta.setVisible(!activar);
        btnNuevaVenta.setVisible(activar);
    }

    private void mensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    private void limpiar() {
        txtCliente.setText("");
        txtCantidad.setText("");
        txtArea.setText("");
        txtCliente.requestFocus();
    }

    void imprimir() {
        imprimir("");
    }

    void imprimir(String s) {
        txtArea.append(s + "\n");
    }

    String leerTextFieldString(JTextField field) {
        return field.getText().trim();
    }
}