package Vistas;

import Conexion.ConexionBD;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class PanelClientes extends JPanel {

    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtCorreo;
    private JTextField txtTelefono;
    private JTextField txtDocumento;

    private JComboBox<String> cbEstado;

    private JTable tablaClientes;
    private DefaultTableModel modeloTabla;

    private int idClienteSeleccionado = -1;

    public PanelClientes() {

        setLayout(null);
        setBackground(Color.WHITE);

        iniciarComponentes();
        cargarClientes();
    }

    private void iniciarComponentes() {

        JLabel titulo = new JLabel(
                "GESTIÓN DE CLIENTES"
        );

        titulo.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        titulo.setBounds(30,20,400,30);

        add(titulo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30,80,100,25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(130,80,200,30);
        add(txtNombre);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(360,80,100,25);
        add(lblApellido);

        txtApellido = new JTextField();
        txtApellido.setBounds(450,80,200,30);
        add(txtApellido);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(30,130,100,25);
        add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(130,130,200,30);
        add(txtCorreo);

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(360,130,100,25);
        add(lblTelefono);

        txtTelefono = new JTextField();
        txtTelefono.setBounds(450,130,200,30);
        add(txtTelefono);

        JLabel lblDocumento =
                new JLabel("Documento:");

        lblDocumento.setBounds(30,180,100,25);

        add(lblDocumento);

        txtDocumento = new JTextField();

        txtDocumento.setBounds(130,180,200,30);

        add(txtDocumento);

        JLabel lblEstado =
                new JLabel("Estado:");

        lblEstado.setBounds(360,180,100,25);

        add(lblEstado);

        cbEstado =
                new JComboBox<>();

        cbEstado.addItem("Activo");
        cbEstado.addItem("Inactivo");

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

        modeloTabla =
                new DefaultTableModel();

        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Apellido");
        modeloTabla.addColumn("Correo");
        modeloTabla.addColumn("Teléfono");
        modeloTabla.addColumn("Documento");
        modeloTabla.addColumn("Estado");

        tablaClientes =
                new JTable(modeloTabla);

        JScrollPane scroll =
                new JScrollPane(tablaClientes);

        scroll.setBounds(30,330,900,250);

        add(scroll);

        // EVENTOS

        btnGuardar.addActionListener(e -> guardarCliente());

        btnActualizar.addActionListener(
                e -> actualizarCliente()
        );

        btnEliminar.addActionListener(
                e -> eliminarCliente()
        );

        btnLimpiar.addActionListener(
                e -> limpiarCampos()
        );

        tablaClientes.getSelectionModel()
                .addListSelectionListener(e -> seleccionarFila());
    }

    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);

        boton.setFocusPainted(false);

        boton.setBackground(
                new Color(52,152,219)
        );

        boton.setForeground(Color.WHITE);

        boton.setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        return boton;
    }

    private void guardarCliente() {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "INSERT INTO clientes " +
                    "(nombre, apellido, correo, telefono, documento_identidad, estado) " +
                    "VALUES (?,?,?,?,?,?)";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, txtNombre.getText());
            ps.setString(2, txtApellido.getText());
            ps.setString(3, txtCorreo.getText());
            ps.setString(4, txtTelefono.getText());
            ps.setString(5, txtDocumento.getText());
            ps.setString(6, cbEstado.getSelectedItem().toString());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente guardado"
            );

            cargarClientes();
            limpiarCampos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }

    private void cargarClientes() {

        modeloTabla.setRowCount(0);

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT * FROM clientes";

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                Object[] fila = {

                        rs.getInt("id_cliente"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("correo"),
                        rs.getString("telefono"),
                        rs.getString("documento_identidad"),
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
                tablaClientes.getSelectedRow();

        if(fila >= 0) {

            idClienteSeleccionado =
                    Integer.parseInt(
                            modeloTabla.getValueAt(fila,0).toString()
                    );

            txtNombre.setText(
                    modeloTabla.getValueAt(fila,1).toString()
            );

            txtApellido.setText(
                    modeloTabla.getValueAt(fila,2).toString()
            );

            txtCorreo.setText(
                    modeloTabla.getValueAt(fila,3).toString()
            );

            txtTelefono.setText(
                    modeloTabla.getValueAt(fila,4).toString()
            );

            txtDocumento.setText(
                    modeloTabla.getValueAt(fila,5).toString()
            );

            cbEstado.setSelectedItem(
                    modeloTabla.getValueAt(fila,6).toString()
            );
        }
    }

    private void actualizarCliente() {

        if(idClienteSeleccionado == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un cliente"
            );

            return;
        }

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "UPDATE clientes SET " +
                    "nombre=?, apellido=?, correo=?, telefono=?, documento_identidad=?, estado=? " +
                    "WHERE id_cliente=?";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, txtNombre.getText());
            ps.setString(2, txtApellido.getText());
            ps.setString(3, txtCorreo.getText());
            ps.setString(4, txtTelefono.getText());
            ps.setString(5, txtDocumento.getText());
            ps.setString(6, cbEstado.getSelectedItem().toString());

            ps.setInt(7, idClienteSeleccionado);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente actualizado"
            );

            cargarClientes();
            limpiarCampos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }

    private void eliminarCliente() {

        if(idClienteSeleccionado == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un cliente"
            );

            return;
        }

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "DELETE FROM clientes WHERE id_cliente=?";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setInt(1, idClienteSeleccionado);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente eliminado"
            );

            cargarClientes();
            limpiarCampos();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }

    private void limpiarCampos() {

        txtNombre.setText("");
        txtApellido.setText("");
        txtCorreo.setText("");
        txtTelefono.setText("");
        txtDocumento.setText("");

        cbEstado.setSelectedIndex(0);

        idClienteSeleccionado = -1;
    }
}