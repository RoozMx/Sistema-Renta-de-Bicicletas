package Vistas;

import Conexion.ConexionBD;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.sql.*;

public class PanelIncidencias extends JPanel {

    private JComboBox<String> cbRentas;

    private JComboBox<String> cbTipo;

    private JTextArea txtDescripcion;

    private JTextField txtCosto;

    private JTable tabla;

    private DefaultTableModel modelo;

    public PanelIncidencias() {

        setLayout(null);

        setBackground(Color.WHITE);

        iniciarComponentes();

        cargarRentas();

        cargarIncidencias();
    }

    private void iniciarComponentes() {

        JLabel titulo =
                new JLabel("GESTIÓN INCIDENCIAS");

        titulo.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        titulo.setBounds(30,20,500,30);

        add(titulo);

        // =========================
        // RENTAS
        // =========================

        JLabel lblRenta =
                new JLabel("Renta:");

        lblRenta.setBounds(30,80,100,25);

        add(lblRenta);

        cbRentas =
                new JComboBox<>();

        cbRentas.setBounds(130,80,300,30);

        add(cbRentas);

        // =========================
        // TIPO
        // =========================

        JLabel lblTipo =
                new JLabel("Tipo:");

        lblTipo.setBounds(30,140,100,25);

        add(lblTipo);

        cbTipo =
                new JComboBox<>();

        cbTipo.addItem("Daño");
        cbTipo.addItem("Retraso");
        cbTipo.addItem("Pérdida");
        cbTipo.addItem("Accidente");
        cbTipo.addItem("Otro");

        cbTipo.setBounds(130,140,200,30);

        add(cbTipo);

        // =========================
        // DESCRIPCIÓN
        // =========================

        JLabel lblDesc =
                new JLabel("Descripción:");

        lblDesc.setBounds(30,200,100,25);

        add(lblDesc);

        txtDescripcion =
                new JTextArea();

        JScrollPane scrollDesc =
                new JScrollPane(txtDescripcion);

        scrollDesc.setBounds(130,200,400,100);

        add(scrollDesc);

        // =========================
        // COSTO
        // =========================

        JLabel lblCosto =
                new JLabel("Costo:");

        lblCosto.setBounds(30,330,100,25);

        add(lblCosto);

        txtCosto =
                new JTextField();

        txtCosto.setBounds(130,330,150,30);

        add(txtCosto);

        // =========================
        // BOTÓN
        // =========================

        JButton btnGuardar =
                crearBoton("Registrar");

        btnGuardar.setBounds(320,330,170,40);

        add(btnGuardar);

        // =========================
        // TABLA
        // =========================

        modelo =
                new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Renta");
        modelo.addColumn("Bicicleta");
        modelo.addColumn("Tipo");
        modelo.addColumn("Descripción");
        modelo.addColumn("Costo");
        modelo.addColumn("Fecha");

        tabla =
                new JTable(modelo);

        JScrollPane scroll =
                new JScrollPane(tabla);

        scroll.setBounds(30,400,1100,220);

        add(scroll);

        btnGuardar.addActionListener(
                e -> registrarIncidencia()
        );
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

    private void cargarRentas() {

        cbRentas.removeAllItems();

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT r.id_renta, b.codigo_bicicleta " +
                    "FROM rentas r " +
                    "INNER JOIN bicicletas b " +
                    "ON r.id_bicicleta=b.id_bicicleta";

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                cbRentas.addItem(

                        rs.getInt("id_renta")
                                + " - "
                                + rs.getString("codigo_bicicleta")
                );
            }

        } catch(Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    private void registrarIncidencia() {

        try {

            String seleccion =
                    cbRentas.getSelectedItem().toString();

            int idRenta =
                    Integer.parseInt(
                            seleccion.split(" - ")[0]
                    );

            Connection conexion =
                    ConexionBD.conectar();

            // OBTENER ID BICICLETA

            String sqlBici =
                    "SELECT id_bicicleta " +
                    "FROM rentas " +
                    "WHERE id_renta=?";

            PreparedStatement psBici =
                    conexion.prepareStatement(sqlBici);

            psBici.setInt(1,idRenta);

            ResultSet rs =
                    psBici.executeQuery();

            int idBici = 0;

            if(rs.next()) {

                idBici =
                        rs.getInt("id_bicicleta");
            }

            String sql =
                    "INSERT INTO incidencias_renta " +
                    "(id_renta,id_bicicleta,tipo_incidencia,descripcion,costo_generado) " +
                    "VALUES (?,?,?,?,?)";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setInt(1,idRenta);

            ps.setInt(2,idBici);

            ps.setString(
                    3,
                    cbTipo.getSelectedItem().toString()
            );

            ps.setString(
                    4,
                    txtDescripcion.getText()
            );

            ps.setDouble(
                    5,
                    Double.parseDouble(
                            txtCosto.getText()
                    )
            );

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Incidencia registrada"
            );

            cargarIncidencias();

        } catch(Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    private void cargarIncidencias() {

        modelo.setRowCount(0);

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT " +
                    "i.id_incidencia, " +
                    "i.id_renta, " +
                    "b.codigo_bicicleta, " +
                    "i.tipo_incidencia, " +
                    "i.descripcion, " +
                    "i.costo_generado, " +
                    "i.fecha_reporte " +
                    "FROM incidencias_renta i " +
                    "INNER JOIN bicicletas b " +
                    "ON i.id_bicicleta=b.id_bicicleta";

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                Object[] fila = {

                        rs.getInt("id_incidencia"),
                        rs.getInt("id_renta"),
                        rs.getString("codigo_bicicleta"),
                        rs.getString("tipo_incidencia"),
                        rs.getString("descripcion"),
                        rs.getDouble("costo_generado"),
                        rs.getTimestamp("fecha_reporte")
                };

                modelo.addRow(fila);
            }

        } catch(Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }
}