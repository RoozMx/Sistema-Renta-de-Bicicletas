package Vistas;

import Conexion.ConexionBD;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.sql.*;

public class PanelPagos extends JPanel {

    private JTable tablaPagos;

    private DefaultTableModel modeloTabla;

    private JTextField txtTotalIngresos;

    public PanelPagos() {

        setLayout(null);

        setBackground(Color.WHITE);

        iniciarComponentes();

        cargarPagos();

        calcularIngresos();
    }

    private void iniciarComponentes() {

        JLabel titulo =
                new JLabel("GESTIÓN DE PAGOS");

        titulo.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        titulo.setBounds(30,20,400,30);

        add(titulo);

        // =========================
        // TOTAL INGRESOS
        // =========================

        JLabel lblIngresos =
                new JLabel("Ingresos Totales:");

        lblIngresos.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        lblIngresos.setBounds(750,20,160,30);

        add(lblIngresos);

        txtTotalIngresos =
                new JTextField();

        txtTotalIngresos.setEditable(false);

        txtTotalIngresos.setFont(
                new Font("Arial", Font.BOLD, 18)
        );

        txtTotalIngresos.setBounds(920,20,180,35);

        add(txtTotalIngresos);

        // =========================
        // TABLA
        // =========================

        modeloTabla =
                new DefaultTableModel();

        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Cliente");
        modeloTabla.addColumn("Bicicleta");
        modeloTabla.addColumn("Subtotal");
        modeloTabla.addColumn("IVA");
        modeloTabla.addColumn("Penalización");
        modeloTabla.addColumn("Total");
        modeloTabla.addColumn("Método Pago");
        modeloTabla.addColumn("Referencia");
        modeloTabla.addColumn("Fecha Pago");

        tablaPagos =
                new JTable(modeloTabla);

        JScrollPane scroll =
                new JScrollPane(tablaPagos);

        scroll.setBounds(30,80,1100,500);

        add(scroll);

        // =========================
        // BOTÓN ACTUALIZAR
        // =========================

        JButton btnActualizar =
                crearBoton("Actualizar");

        btnActualizar.setBounds(30,600,180,40);

        add(btnActualizar);

        btnActualizar.addActionListener(e -> {

            cargarPagos();

            calcularIngresos();
        });
    }

    private JButton crearBoton(String texto) {

        JButton boton =
                new JButton(texto);

        boton.setBackground(
                new Color(52,152,219)
        );

        boton.setForeground(Color.WHITE);

        boton.setFocusPainted(false);

        boton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        return boton;
    }

    private void cargarPagos() {

        modeloTabla.setRowCount(0);

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT " +
                    "p.id_pago, " +
                    "c.nombre, " +
                    "b.codigo_bicicleta, " +
                    "p.subtotal, " +
                    "p.iva, " +
                    "p.penalizacion, " +
                    "p.total, " +
                    "p.metodo_pago, " +
                    "p.referencia_pago, " +
                    "p.fecha_pago " +
                    "FROM pagos p " +
                    "INNER JOIN rentas r " +
                    "ON p.id_renta = r.id_renta " +
                    "INNER JOIN clientes c " +
                    "ON r.id_cliente = c.id_cliente " +
                    "INNER JOIN bicicletas b " +
                    "ON r.id_bicicleta = b.id_bicicleta " +
                    "ORDER BY p.fecha_pago DESC";

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                Object[] fila = {

                        rs.getInt("id_pago"),
                        rs.getString("nombre"),
                        rs.getString("codigo_bicicleta"),
                        rs.getDouble("subtotal"),
                        rs.getDouble("iva"),
                        rs.getDouble("penalizacion"),
                        rs.getDouble("total"),
                        rs.getString("metodo_pago"),
                        rs.getString("referencia_pago"),
                        rs.getTimestamp("fecha_pago")
                };

                modeloTabla.addRow(fila);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }

    private void calcularIngresos() {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT SUM(total) ingresos " +
                    "FROM pagos";

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            if(rs.next()) {

                double ingresos =
                        rs.getDouble("ingresos");

                txtTotalIngresos.setText(
                        "L " +
                        String.format("%.2f", ingresos)
                );
            }

        } catch(Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }
}