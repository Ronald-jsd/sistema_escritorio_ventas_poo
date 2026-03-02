package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Menu extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JMenuBar menuBar;
    private JMenu mnMantenimiento;
    private JMenuItem mntmClientes;
    private JMenuItem mntmProductos;
    private JMenu mnVentas;
    private JMenuItem mnIngresarVenta;
    private JMenu mnAlmacen;
    private JMenuItem mnActualizarStock;
    private JMenu mnReportes;
    private JMenuItem mnListadoVentas;
    private JMenuItem mnListadoStockMinimo;
    private JMenuItem mnUnidadesVendidas;
    private JMenuItem mnTotalAcumulado;
    private JDesktopPane escritorio;
    private JMenu mnSesion;
    private JMenuItem mnCerrarSesion;


    /**
     * Create the frame.
     */
    public Menu() {
        setTitle("Flota Estelar Store - Sistema de Ventas");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        contentPane = new JPanel(new BorderLayout());
        contentPane.setBackground(Color.WHITE);
        setContentPane(contentPane);

        menuBar = new JMenuBar();
        menuBar.setBackground(new Color(245, 245, 245));
        setJMenuBar(menuBar);

        mnMantenimiento = new JMenu("Mantenimiento");
        mnVentas = new JMenu("Ventas");
        mnAlmacen = new JMenu("Almacén");
        mnReportes = new JMenu("Reportes");
        mnSesion = new JMenu("Sesión");

        menuBar.add(mnMantenimiento);
        menuBar.add(mnVentas);
        menuBar.add(mnAlmacen);
        menuBar.add(mnReportes);
        menuBar.add(mnSesion);

        mntmClientes = new JMenuItem("Clientes");
        mntmProductos = new JMenuItem("Productos");
        mnIngresarVenta = new JMenuItem("Ingresar venta");
        mnActualizarStock = new JMenuItem("Actualizar Stock");
        mnListadoVentas = new JMenuItem("Listado general de ventas");
        mnListadoStockMinimo = new JMenuItem("Productos | Stock bajo");
        mnUnidadesVendidas = new JMenuItem("Productos | Unidades vendidas");
        mnTotalAcumulado = new JMenuItem("Productos | Importe total ventas");
        mnCerrarSesion = new JMenuItem("Cerrar sesión");

        mnMantenimiento.add(mntmClientes);
        mnMantenimiento.add(mntmProductos);
        mnVentas.add(mnIngresarVenta);
        mnAlmacen.add(mnActualizarStock);
        mnReportes.add(mnListadoVentas);
        mnReportes.add(mnListadoStockMinimo);
        mnReportes.add(mnUnidadesVendidas);
        mnReportes.add(mnTotalAcumulado);
        mnSesion.add(mnCerrarSesion);

        mntmClientes.addActionListener(this);
        mntmProductos.addActionListener(this);
        mnIngresarVenta.addActionListener(this);
        mnActualizarStock.addActionListener(this);
        mnListadoVentas.addActionListener(this);
        mnListadoStockMinimo.addActionListener(this);
        mnUnidadesVendidas.addActionListener(this);
        mnTotalAcumulado.addActionListener(this);
        mnCerrarSesion.addActionListener(this);

        JPanel dashboard = new JPanel(new GridBagLayout());
        dashboard.setBackground(Color.WHITE);

        JLabel lblBienvenida = new JLabel("Bienvenido al Sistema de Ventas");
        lblBienvenida.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblBienvenida.setForeground(new Color(60, 60, 60));

        JLabel lblSub = new JLabel("Seleccione una opción del menú superior");
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSub.setForeground(Color.GRAY);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        dashboard.add(lblBienvenida, gbc);
        gbc.gridy = 1;
        dashboard.add(lblSub, gbc);

        contentPane.add(dashboard, BorderLayout.CENTER);
    }


    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == mntmProductos) {
            actionPerformedMntmProductos(e);
        }
        if (e.getSource() == mntmClientes) {
            actionPerformedMntmClientes(e);
        }
        if (e.getSource() == mnIngresarVenta) {
            actionPerformedVentas(e);
        }
        if (e.getSource() == mnActualizarStock) {
            actionPerformedActualizarStock();
        }
        if (e.getSource() == mnListadoVentas) {
            actionPerformedReportes("rpt1");
        }
        if (e.getSource() == mnListadoStockMinimo) {
            actionPerformedReportes("rpt2");
        }
        if (e.getSource() == mnUnidadesVendidas) {
            actionPerformedReportes("rpt3");
        }
        if (e.getSource() == mnTotalAcumulado) {
            actionPerformedReportes("rpt4");
        }
        if (e.getSource() == mnCerrarSesion) {
            cerrarSesion();
        }

    }

    private void cerrarSesion() {
        int opcion = javax.swing.JOptionPane.showConfirmDialog(
                this,
                "¿Deseas cerrar sesión?",
                "Cerrar sesión",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (opcion == javax.swing.JOptionPane.YES_OPTION) {
            this.dispose();
            FrmLogin login = new FrmLogin();
            login.setLocationRelativeTo(null);
            login.setVisible(true);
        }
    }

    protected void actionPerformedMntmClientes(ActionEvent e) {
        FrmCliente dp = new FrmCliente();
        dp.setLocationRelativeTo(this);
        dp.setVisible(true);
    }

    protected void actionPerformedMntmProductos(ActionEvent e) {
        FrmProducto dp = new FrmProducto();
        dp.setLocationRelativeTo(this);
        dp.setVisible(true);
    }

    protected void actionPerformedVentas(ActionEvent e) {
        FrmVentas frmVentas = new FrmVentas();
        frmVentas.setLocationRelativeTo(this);
        frmVentas.setVisible(true);
    }

    protected void actionPerformedActualizarStock() {
        FrmAlmacen frmAlmacen = new FrmAlmacen();
        frmAlmacen.setLocationRelativeTo(this);
        frmAlmacen.setVisible(true);
    }

    protected void actionPerformedReportes(String reporte) {
        FrmReportes frmReportes = new FrmReportes(reporte);
        frmReportes.setLocationRelativeTo(this);
        frmReportes.setVisible(true);
    }
}
