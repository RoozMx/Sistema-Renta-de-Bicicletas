package Vistas;

import Conexion.ConexionBD;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.sql.*;

public class PanelBicicletas extends JPanel {

    private JTextField txtCodigo;
    private JTextField txtModelo;
    private JTextField txtColor;
    private JTextField txtPrecio;

    private JComboBox<String> cbTipo;
    private JComboBox<String> cbEstado;

    private JTable tablaBicicletas;
    private DefaultTableModel modeloTabla;

    private int idBicicletaSeleccionada = -1;

    public PanelBicicletas() {

        setLayout(null);

        setBackground(Color.WHITE);

        iniciarComponentes();

        cargarTipos();

        cargarBicicletas();
    }

    private void iniciarComponentes() {

        JLabel titulo = new JLabel(
                "GESTIÓN DE BICICLETAS"
        );

        titulo.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        titulo.setBounds(30,20,400,30);

        add(titulo);

        JLabel lblCodigo = new JLabel("Código:");
        lblCodigo.setBounds(30,80,100,25);
        add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(130,80,200,30);
        add(txtCodigo);

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(360,80,100,25);
        add(lblTipo);

        cbTipo = new JComboBox<>();
        cbTipo.setBounds(450,80,200,30);
        add(cbTipo);

        JLabel lblModelo = new JLabel("Modelo:");
        lblModelo.setBounds(30,130,100,25);
        add(lblModelo);

        txtModelo = new JTextField();
        txtModelo.setBounds(130,130,200,30);
        add(txtModelo);

        JLabel lblColor = new JLabel("Color:");
        lblColor.setBounds(360,130,100,25);
        add(lblColor);

        txtColor = new JTextField();
        txtColor.setBounds(450,130,200,30);
        add(txtColor);

        JLabel lblPrecio = new JLabel("Precio/Hora:");
        lblPrecio.setBounds(30,180,100,25);
        add(lblPrecio);

        txtPrecio = new JTextField();
        txtPrecio.setBounds(130,180,200,30);
        add(txtPrecio);

        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setBounds(360,180,100,25);
        add(lblEstado);

        cbEstado = new JComboBox<>();

        cbEstado.addItem("Disponible");
        cbEstado.addItem("Rentada");
        cbEstado.addItem("Mantenimiento");
        cbEstado.addItem("Fuera de Servicio");

        cbEstado.setBounds(450,180,200,30);

        add(cbEstado);

        JButton btnGuardar =
                crearBoton("Guardar");

        btnGuardar.setBounds(30,250,120,40);

        add(btnGuardar);

        JButton btnActualizar =
                crearBoton("Actualizar");

        btnActualizar.setBounds(170,250,120,40);

        add(btnActualizar);

        JButton btnEliminar =
                crearBoton("Eliminar");

        btnEliminar.setBounds(310,250,120,40);

        add(btnEliminar);

        JButton btnLimpiar =
                crearBoton("Limpiar");

        btnLimpiar.setBounds(450,250,120,40);

        add(btnLimpiar);

        modeloTabla = new DefaultTableModel();

        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Código");
        modeloTabla.addColumn("Tipo");
        modeloTabla.addColumn("Modelo");
        modeloTabla.addColumn("Color");
        modeloTabla.addColumn("Precio");
        modeloTabla.addColumn("Estado");

        tablaBicicletas =
                new JTable(modeloTabla);

        JScrollPane scroll =
                new JScrollPane(tablaBicicletas);

        scroll.setBounds(30,330,900,250);

        add(scroll);

        // EVENTOS

        btnGuardar.addActionListener(
                e -> guardarBicicleta()
        );

        btnActualizar.addActionListener(
                e -> actualizarBicicleta()
        );

        btnEliminar.addActionListener(
                e -> eliminarBicicleta()
        );

        btnLimpiar.addActionListener(
                e -> limpiarCampos()
        );

        tablaBicicletas.getSelectionModel()
                .addListSelectionListener(
                        e -> seleccionarFila()
                );
    }

    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);

        boton.setFocusPainted(false);

        boton.setBackground(
                new Color(46,204,113)
        );

        boton.setForeground(Color.WHITE);

        boton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        return boton;
    }

    private void cargarTipos() {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT nombre_tipo FROM tipos_bicicleta";

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                cbTipo.addItem(
                        rs.getString("nombre_tipo")
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }

    private int obtenerIdTipo(String nombreTipo) {

        int id = 0;

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT id_tipo FROM tipos_bicicleta " +
                    "WHERE nombre_tipo=?";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1,nombreTipo);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                id = rs.getInt("id_tipo");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }

        return id;
    }

    private void guardarBicicleta() {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "INSERT INTO bicicletas " +
                    "(codigo_bicicleta,id_tipo,modelo,color,precio_hora,estado) " +
                    "VALUES (?,?,?,?,?,?)";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, txtCodigo.getText());

            ps.setInt(
                    2,
                    obtenerIdTipo(
                            cbTipo.getSelectedItem().toString()
                    )
            );

            ps.setString(3, txtModelo.getText());

            ps.setString(4, txtColor.getText());

            ps.setDouble(
                    5,
                    Double.parseDouble(txtPrecio.getText())
            );

            ps.setString(
                    6,
                    cbEstado.getSelectedItem().toString()
            );

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Bicicleta guardada"
            );

            cargarBicicletas();

            limpiarCampos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }

    private void cargarBicicletas() {

        modeloTabla.setRowCount(0);

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT b.id_bicicleta, " +
                    "b.codigo_bicicleta, " +
                    "t.nombre_tipo, " +
                    "b.modelo, " +
                    "b.color, " +
                    "b.precio_hora, " +
                    "b.estado " +
                    "FROM bicicletas b " +
                    "INNER JOIN tipos_bicicleta t " +
                    "ON b.id_tipo=t.id_tipo";

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                Object[] fila = {

                        rs.getInt("id_bicicleta"),
                        rs.getString("codigo_bicicleta"),
                        rs.getString("nombre_tipo"),
                        rs.getString("modelo"),
                        rs.getString("color"),
                        rs.getDouble("precio_hora"),
                        rs.getString("estado")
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

    private void seleccionarFila() {

        int fila =
                tablaBicicletas.getSelectedRow();

        if(fila >= 0) {

            idBicicletaSeleccionada =
                    Integer.parseInt(
                            modeloTabla.getValueAt(fila,0).toString()
                    );

            txtCodigo.setText(
                    modeloTabla.getValueAt(fila,1).toString()
            );

            cbTipo.setSelectedItem(
                    modeloTabla.getValueAt(fila,2).toString()
            );

            txtModelo.setText(
                    modeloTabla.getValueAt(fila,3).toString()
            );

            txtColor.setText(
                    modeloTabla.getValueAt(fila,4).toString()
            );

            txtPrecio.setText(
                    modeloTabla.getValueAt(fila,5).toString()
            );

            cbEstado.setSelectedItem(
                    modeloTabla.getValueAt(fila,6).toString()
            );
        }
    }

    private void actualizarBicicleta() {

        if(idBicicletaSeleccionada == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione una bicicleta"
            );

            return;
        }

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "UPDATE bicicletas SET " +
                    "codigo_bicicleta=?, id_tipo=?, modelo=?, color=?, precio_hora=?, estado=? " +
                    "WHERE id_bicicleta=?";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, txtCodigo.getText());

            ps.setInt(
                    2,
                    obtenerIdTipo(
                            cbTipo.getSelectedItem().toString()
                    )
            );

            ps.setString(3, txtModelo.getText());

            ps.setString(4, txtColor.getText());

            ps.setDouble(
                    5,
                    Double.parseDouble(txtPrecio.getText())
            );

            ps.setString(
                    6,
                    cbEstado.getSelectedItem().toString()
            );

            ps.setInt(7,idBicicletaSeleccionada);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Bicicleta actualizada"
            );

            cargarBicicletas();

            limpiarCampos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }

    private void eliminarBicicleta() {

        if(idBicicletaSeleccionada == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione una bicicleta"
            );

            return;
        }

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "DELETE FROM bicicletas " +
                    "WHERE id_bicicleta=?";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setInt(1,idBicicletaSeleccionada);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Bicicleta eliminada"
            );

            cargarBicicletas();

            limpiarCampos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }

    private void limpiarCampos() {

        txtCodigo.setText("");
        txtModelo.setText("");
        txtColor.setText("");
        txtPrecio.setText("");

        cbTipo.setSelectedIndex(0);
        cbEstado.setSelectedIndex(0);

        idBicicletaSeleccionada = -1;
    }
}