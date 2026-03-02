package gui;

import arreglos.ArrayCliente;
import arreglos.ArrayProducto;
import arreglos.ArrayVenta;
import clases.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class FrmReportes extends JDialog {

    private static final long serialVersionUID = 1L;
    ArrayVenta arregloVenta = new ArrayVenta();
    ArrayCliente arregloCliente = new ArrayCliente();
    ArrayProducto arregloProducto = new ArrayProducto();
    Producto producto;
    private DefaultTableModel modelo;
    private JScrollPane scrollPane;
    private JTable tblReporte;

    public FrmReportes(String reporte) {
        setResizable(false);
        setBounds(100, 100, 810, 468);
        getContentPane().setLayout(null);

        scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 22, 775, 402);
        getContentPane().add(scrollPane);

        tblReporte = new JTable();
        scrollPane.setViewportView(tblReporte);
        tblReporte.setEnabled(false);
        tblReporte.setFillsViewportHeight(true);

        modelo = new DefaultTableModel();

        datosPorReporte(reporte);
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    FrmReportes dialog = new FrmReportes("");
                    dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
                    dialog.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    private void datosPorReporte(String reporte) {
        ArrayList<Object[]> datos = new ArrayList<>();

        switch (reporte) {
            case "rpt1":
                setTitle("Reporte General de Ventas");
                modelo.addColumn("Código venta");
                modelo.addColumn("Código cliente");
                modelo.addColumn("Código producto");
                modelo.addColumn("Fecha");
                modelo.addColumn("Importe subtotal");
                modelo.addColumn("Importe IGV");
                modelo.addColumn("Importe total");
                tblReporte.setModel(modelo);

                ReporteVentas reporteVentas = new ReporteVentas(arregloVenta);
                datos = reporteVentas.obtenerDatos();
                break;
            case "rpt2":
                setTitle("Productos | Stock bajo");
                modelo.addColumn("Código producto");
                modelo.addColumn("Nombre producto");
                modelo.addColumn("Stock actual");
                modelo.addColumn("Stock mínimo");
                tblReporte.setModel(modelo);

                ReporteProductosStockMinimo reporteStockMinimo = new ReporteProductosStockMinimo(arregloProducto);
                datos = reporteStockMinimo.obtenerDatos();
                break;
            case "rpt3":
                setTitle("Productos | Unidades vendidas");
                modelo.addColumn("Código producto");
                modelo.addColumn("Nombre producto");
                modelo.addColumn("Cantidad unidades vendidas");
                tblReporte.setModel(modelo);

                ReporteProductosUnidadesVendidas reporteUnidadesVendidas = new ReporteProductosUnidadesVendidas(
                        arregloProducto, arregloVenta);
                datos = reporteUnidadesVendidas.obtenerDatos();
                break;
            case "rpt4":
                setTitle("Productos | Importe total ventas");
                modelo.addColumn("Código producto");
                modelo.addColumn("Nombre producto");
                modelo.addColumn("Importe total acumulado");
                tblReporte.setModel(modelo);

                ReporteProductosImporteTotal reporteImporteTotal =
                        new ReporteProductosImporteTotal(
                                arregloProducto, arregloVenta
                        );

                datos = reporteImporteTotal.obtenerDatos();
                break;
        }

        for (Object[] fila : datos) {
            modelo.addRow(fila);
        }
    }
}