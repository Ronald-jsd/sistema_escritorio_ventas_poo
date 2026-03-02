package gui;

import arreglos.ArrayProducto;
import clases.Producto;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.Serial;

public class FrmAlmacen extends JDialog {

    @Serial
    private static final long serialVersionUID = 1L;
    ArrayProducto aP = new ArrayProducto();
    Producto producto;
    private JTextField txtCantidad;
    private JButton btnGuardarStock;
    private JComboBox<Producto> cboProducto;


    public FrmAlmacen() {
        setTitle("Almacén");
        setBounds(100, 100, 548, 257);
        getContentPane().setLayout(new BorderLayout());
        JPanel contentPanel = new JPanel();
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        contentPanel.setLayout(null);

        JLabel lblCodigo = new JLabel("Código del producto :");
        lblCodigo.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblCodigo.setBounds(69, 50, 152, 13);
        contentPanel.add(lblCodigo);

        cboProducto = new JComboBox<>();
        cboProducto.setBackground(SystemColor.menu);
        cboProducto.setForeground(SystemColor.desktop);
        cboProducto.setModel(new DefaultComboBoxModel<>(aP.obtenerProductosCombo()));
        cboProducto.addActionListener(e -> cboProductosActionPerformed());
        cboProducto.setBounds(299, 43, 175, 26);
        contentPanel.add(cboProducto);

        JLabel lblCantidad = new JLabel("Unidades a añadir:");
        lblCantidad.setFont(new Font("Tahoma", Font.PLAIN, 10));
        lblCantidad.setBounds(69, 86, 137, 13);
        contentPanel.add(lblCantidad);

        txtCantidad = new JTextField();
        txtCantidad.setBounds(299, 79, 175, 26);
        txtCantidad.setColumns(10);
        contentPanel.add(txtCantidad);
        txtCantidad.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
                int key = e.getKeyChar();
                boolean numeros = key >= 48 && key <= 57;
                if (!numeros) {
                    e.consume();
                }
            }
        });

        btnGuardarStock = new JButton("Guardar Stock");
        btnGuardarStock.addActionListener(this::btnGuardarStockActionPerformed);
        btnGuardarStock.setBounds(299, 138, 175, 26);
        contentPanel.add(btnGuardarStock);

        JPanel buttonPane = new JPanel();
        buttonPane.setLayout(new FlowLayout(FlowLayout.RIGHT));
        getContentPane().add(buttonPane, BorderLayout.SOUTH);

        valorProducto();
    }

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        try {
            FrmAlmacen dialog = new FrmAlmacen();
            dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
            dialog.setVisible(true);
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    protected void btnGuardarStockActionPerformed(ActionEvent arg0) {
        try {
            int cantidad = leerCantidadUnid();
            if (!validarZero(cantidad)) return;

            int newStock = producto.getStockActual() + cantidad;

            if (newStock > producto.getStockMaximo()) {
                String msg = """
                        No se puede guardar el nuevo stock excede el maximo establecido:
                        Stock maximo: %d
                        Stock actual: %d
                        
                        """.formatted(producto.getStockMaximo(), producto.getStockActual());
                mensaje(msg);
            } else if (newStock < producto.getStockMinimo()) {
                mensaje("No se puede guardar el nuevo stock es menos que el minimo establecido: " +
                        "\nStock minimo:" + producto.getStockMinimo() +
                        "\nStock actual: " + producto.getStockActual());

            } else calculo2(newStock);
        } catch (Exception e) {
            mensaje("Escriba la cantidad por favor");
        }
    }

    boolean validarZero(int cantidad) {
        if (cantidad == 0) {
            mensaje("No está permitido guardar 0 unidades.");
            return false;
        }
        return true;
    }

    private void calculo2(int newStock) {
        int respuesta = JOptionPane.showConfirmDialog(
                this, "¿Desea guardar los cambios?", "Confirmación",
                JOptionPane.YES_NO_OPTION);
        if (respuesta == JOptionPane.YES_OPTION) {
            producto.setStockActual(newStock);
            aP.actualizarArchivo();
            mensaje("Nuevo stock agregado con éxito");
            txtCantidad.requestFocus();
        } else {
            mensaje("Operación cancelada");
        }
    }

    protected void cboProductosActionPerformed() {
        int indexProduct = cboProducto.getSelectedIndex();
        if (indexProduct != -1) {
            producto = aP.obtener(indexProduct);
        }
    }

    private void valorProducto() {
        cboProductosActionPerformed();
    }

    int leerCantidadUnid() {
        return Integer.parseInt(txtCantidad.getText());
    }

    void mensaje(String cad) {
        JOptionPane.showMessageDialog(this, cad);
    }
}