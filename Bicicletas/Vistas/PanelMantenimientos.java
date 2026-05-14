package Vistas;

import Conexion.ConexionBD;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.sql.*;

public class PanelMantenimientos extends JPanel {

    private JComboBox<String> cbBicicletas;

    private JTextArea txtDescripcion;

    private JTextField txtCosto;

    private JTable tabla;

    private DefaultTableModel modelo;

    public PanelMantenimientos() {

        setLayout(null);

        setBackground(Color.WHITE);

        iniciarComponentes();

        cargarBicicletas();

        cargarMantenimientos();
    }

    private void iniciarComponentes() {

        JLabel titulo =
                new JLabel("GESTIÓN MANTENIMIENTOS");

        titulo.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        titulo.setBounds(30,20,500,30);

        add(titulo);

        // =========================
        // BICICLETA
        // =========================

        JLabel lblBici =
                new JLabel("Bicicleta:");

        lblBici.setBounds(30,80,100,25);

        add(lblBici);

        cbBicicletas =
                new JComboBox<>();

        cbBicicletas.setBounds(130,80,250,30);

        add(cbBicicletas);

        // =========================
        // DESCRIPCIÓN
        // =========================

        JLabel lblDesc =
                new JLabel("Descripción:");

        lblDesc.setBounds(30,140,100,25);

        add(lblDesc);

        txtDescripcion =
                new JTextArea();

        JScrollPane scrollDesc =
                new JScrollPane(txtDescripcion);

        scrollDesc.setBounds(130,140,350,100);

        add(scrollDesc);

        // =========================
        // COSTO
        // =========================

        JLabel lblCosto =
                new JLabel("Costo:");

        lblCosto.setBounds(30,270,100,25);

        add(lblCosto);

        txtCosto =
                new JTextField();

        txtCosto.setBounds(130,270,150,30);

        add(txtCosto);

        // =========================
        // BOTÓN
        // =========================

        JButton btnGuardar =
                crearBoton("Registrar");

        btnGuardar.setBounds(320,270,160,40);

        add(btnGuardar);

        // =========================
        // TABLA
        // =========================

        modelo =
                new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Bicicleta");
        modelo.addColumn("Descripción");
        modelo.addColumn("Costo");
        modelo.addColumn("Fecha");

        tabla =
                new JTable(modelo);

        JScrollPane scroll =
                new JScrollPane(tabla);

        scroll.setBounds(30,340,1000,250);

        add(scroll);

        // EVENTO

        btnGuardar.addActionListener(
                e -> registrarMantenimiento()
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

    private void cargarBicicletas() {

        cbBicicletas.removeAllItems();

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT id_bicicleta,codigo_bicicleta " +
                    "FROM bicicletas";

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                cbBicicletas.addItem(

                        rs.getInt("id_bicicleta")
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

    private void registrarMantenimiento() {

        try {

            int idBici =
                    Integer.parseInt(
                            cbBicicletas.getSelectedItem()
                                    .toString()
                                    .split(" - ")[0]
                    );

            String descripcion =
                    txtDescripcion.getText();

            double costo =
                    Double.parseDouble(
                            txtCosto.getText()
                    );

            Connection conexion =
                    ConexionBD.conectar();

            // INSERT

            String sql =
                    "INSERT INTO mantenimientos " +
                    "(id_bicicleta,descripcion,costo) " +
                    "VALUES (?,?,?)";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setInt(1,idBici);

            ps.setString(2,descripcion);

            ps.setDouble(3,costo);

            ps.executeUpdate();

            // CAMBIAR ESTADO BICI

            String sqlEstado =
                    "UPDATE bicicletas " +
                    "SET estado='Mantenimiento' " +
                    "WHERE id_bicicleta=?";

            PreparedStatement psEstado =
                    conexion.prepareStatement(sqlEstado);

            psEstado.setInt(1,idBici);

            psEstado.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Mantenimiento registrado"
            );

            cargarMantenimientos();

        } catch(Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    private void cargarMantenimientos() {

        modelo.setRowCount(0);

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT " +
                    "m.id_mantenimiento, " +
                    "b.codigo_bicicleta, " +
                    "m.descripcion, " +
                    "m.costo, " +
                    "m.fecha_mantenimiento " +
                    "FROM mantenimientos m " +
                    "INNER JOIN bicicletas b " +
                    "ON m.id_bicicleta=b.id_bicicleta";

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                Object[] fila = {

                        rs.getInt("id_mantenimiento"),
                        rs.getString("codigo_bicicleta"),
                        rs.getString("descripcion"),
                        rs.getDouble("costo"),
                        rs.getTimestamp("fecha_mantenimiento")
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