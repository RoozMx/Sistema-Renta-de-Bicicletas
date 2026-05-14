package Vistas;

import Conexion.ConexionBD;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.sql.*;
import java.time.LocalDateTime;

public class PanelRentas extends JPanel {

    private JComboBox<String> cbClientes;
    private JComboBox<String> cbBicicletas;
    private JComboBox<String> cbMetodoPago;

    private JTextField txtHoras;
    private JTextField txtSubtotal;
    private JTextField txtIVA;
    private JTextField txtTotal;

    private JTable tablaRentas;
    private DefaultTableModel modeloTabla;

    public PanelRentas() {

        setLayout(null);

        setBackground(Color.WHITE);

        iniciarComponentes();

        cargarClientes();

        cargarBicicletas();

        cargarRentas();
    }

    private void iniciarComponentes() {

        JLabel titulo =
                new JLabel("GESTIÓN DE RENTAS");

        titulo.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        titulo.setBounds(30,20,400,30);

        add(titulo);

        
        // CLIENTE
        

        JLabel lblCliente =
                new JLabel("Cliente:");

        lblCliente.setBounds(30,80,100,25);

        add(lblCliente);

        cbClientes =
                new JComboBox<>();

        cbClientes.setBounds(130,80,250,30);

        add(cbClientes);

        
        // BICICLETA
        

        JLabel lblBicicleta =
                new JLabel("Bicicleta:");

        lblBicicleta.setBounds(420,80,100,25);

        add(lblBicicleta);

        cbBicicletas =
                new JComboBox<>();

        cbBicicletas.setBounds(520,80,250,30);

        add(cbBicicletas);

        
        // HORAS
        

        JLabel lblHoras =
                new JLabel("Horas:");

        lblHoras.setBounds(30,140,100,25);

        add(lblHoras);

        txtHoras =
                new JTextField();

        txtHoras.setBounds(130,140,150,30);

        add(txtHoras);

        
        // MÉTODO PAGO
        

        JLabel lblMetodo =
                new JLabel("Método:");

        lblMetodo.setBounds(320,140,100,25);

        add(lblMetodo);

        cbMetodoPago =
                new JComboBox<>();

        cbMetodoPago.addItem("Efectivo");
        cbMetodoPago.addItem("Tarjeta");
        cbMetodoPago.addItem("Transferencia");

        cbMetodoPago.setBounds(420,140,200,30);

        add(cbMetodoPago);

        
        // BOTÓN CALCULAR
        

        JButton btnCalcular =
                crearBoton("Calcular");

        btnCalcular.setBounds(650,140,140,35);

        add(btnCalcular);

        
        // SUBTOTAL
        

        JLabel lblSubtotal =
                new JLabel("Subtotal:");

        lblSubtotal.setBounds(30,210,100,25);

        add(lblSubtotal);

        txtSubtotal =
                new JTextField();

        txtSubtotal.setEditable(false);

        txtSubtotal.setBounds(130,210,150,30);

        add(txtSubtotal);

        
        // IVA
        

        JLabel lblIVA =
                new JLabel("IVA:");

        lblIVA.setBounds(320,210,100,25);

        add(lblIVA);

        txtIVA =
                new JTextField();

        txtIVA.setEditable(false);

        txtIVA.setBounds(420,210,150,30);

        add(txtIVA);

        
        // TOTAL
        

        JLabel lblTotal =
                new JLabel("Total:");

        lblTotal.setBounds(600,210,100,25);

        add(lblTotal);

        txtTotal =
                new JTextField();

        txtTotal.setEditable(false);

        txtTotal.setBounds(680,210,150,30);

        add(txtTotal);

        
        // BOTÓN RENTAR
        

        JButton btnRentar =
                crearBoton("Registrar Renta");

        btnRentar.setBounds(30,280,220,40);

        add(btnRentar);

        
        // BOTÓN DEVOLVER
        

        JButton btnDevolver =
                crearBoton("Registrar Devolución");

        btnDevolver.setBounds(280,280,240,40);

        add(btnDevolver);

        
        // TABLA
        

        modeloTabla =
                new DefaultTableModel();

        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Cliente");
        modeloTabla.addColumn("Bicicleta");
        modeloTabla.addColumn("Horas");
        modeloTabla.addColumn("Total");
        modeloTabla.addColumn("Estado");
        modeloTabla.addColumn("Fecha Inicio");
        modeloTabla.addColumn("Fecha Devolución");

        tablaRentas =
                new JTable(modeloTabla);

        JScrollPane scroll =
                new JScrollPane(tablaRentas);

        scroll.setBounds(30,350,900,230);

        add(scroll);

        
        // EVENTOS
        

        btnCalcular.addActionListener(
                e -> calcularPago()
        );

        btnRentar.addActionListener(
                e -> registrarRenta()
        );

        btnDevolver.addActionListener(
                e -> devolverBicicleta()
        );
    }

    private JButton crearBoton(String texto) {

        JButton boton = new JButton(texto);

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

    private void cargarClientes() {

        cbClientes.removeAllItems();

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT id_cliente, nombre, apellido " +
                    "FROM clientes " +
                    "WHERE estado='Activo'";

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                String cliente =
                        rs.getInt("id_cliente")
                                + " - "
                                + rs.getString("nombre")
                                + " "
                                + rs.getString("apellido");

                cbClientes.addItem(cliente);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    private void cargarBicicletas() {

        cbBicicletas.removeAllItems();

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT id_bicicleta, codigo_bicicleta " +
                    "FROM bicicletas " +
                    "WHERE estado='Disponible'";

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                String bici =
                        rs.getInt("id_bicicleta")
                                + " - "
                                + rs.getString("codigo_bicicleta");

                cbBicicletas.addItem(bici);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    private double obtenerPrecioHora(int idBicicleta) {

        double precio = 0;

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT precio_hora " +
                    "FROM bicicletas " +
                    "WHERE id_bicicleta=?";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setInt(1,idBicicleta);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()) {

                precio =
                        rs.getDouble("precio_hora");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }

        return precio;
    }

    private void calcularPago() {

        try {

            String biciSeleccionada =
                    cbBicicletas.getSelectedItem().toString();

            int idBicicleta =
                    Integer.parseInt(
                            biciSeleccionada.split(" - ")[0]
                    );

            int horas =
                    Integer.parseInt(
                            txtHoras.getText()
                    );

            double precioHora =
                    obtenerPrecioHora(idBicicleta);

            double subtotal =
                    precioHora * horas;

            double iva =
                    subtotal * 0.15;

            double total =
                    subtotal + iva;

            txtSubtotal.setText(
                    String.format("%.2f", subtotal)
            );

            txtIVA.setText(
                    String.format("%.2f", iva)
            );

            txtTotal.setText(
                    String.format("%.2f", total)
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error cálculo"
            );
        }
    }

    private void registrarRenta() {

        try {

            Connection conexion =
                    ConexionBD.conectar();

            conexion.setAutoCommit(false);

            int idCliente =
                    Integer.parseInt(
                            cbClientes.getSelectedItem()
                                    .toString()
                                    .split(" - ")[0]
                    );

            int idBicicleta =
                    Integer.parseInt(
                            cbBicicletas.getSelectedItem()
                                    .toString()
                                    .split(" - ")[0]
                    );

            int horas =
                    Integer.parseInt(txtHoras.getText());

            double subtotal =
                    Double.parseDouble(txtSubtotal.getText());

            double iva =
                    Double.parseDouble(txtIVA.getText());

            double total =
                    Double.parseDouble(txtTotal.getText());

            double precioHora =
                    subtotal / horas;

            
            // INSERTAR RENTA
            

            String sqlRenta =
                    "INSERT INTO rentas " +
                    "(id_cliente,id_bicicleta,id_operador,fecha_devolucion_programada,horas_rentadas,precio_hora_aplicado,estado) " +
                    "VALUES (?,?,?,?,?,?,?)";

            PreparedStatement psRenta =
                    conexion.prepareStatement(
                            sqlRenta,
                            Statement.RETURN_GENERATED_KEYS
                    );

            psRenta.setInt(1,idCliente);

            psRenta.setInt(2,idBicicleta);

            psRenta.setInt(3,1);

            psRenta.setTimestamp(
                    4,
                    Timestamp.valueOf(
                            LocalDateTime.now().plusHours(horas)
                    )
            );

            psRenta.setInt(5,horas);

            psRenta.setDouble(6,precioHora);

            psRenta.setString(7,"Activa");

            psRenta.executeUpdate();

            ResultSet rs =
                    psRenta.getGeneratedKeys();

            int idRenta = 0;

            if(rs.next()) {

                idRenta = rs.getInt(1);
            }

            
            // INSERTAR PAGO
            

            String sqlPago =
                    "INSERT INTO pagos " +
                    "(id_renta,subtotal,iva,total,metodo_pago) " +
                    "VALUES (?,?,?,?,?)";

            PreparedStatement psPago =
                    conexion.prepareStatement(sqlPago);

            psPago.setInt(1,idRenta);

            psPago.setDouble(2,subtotal);

            psPago.setDouble(3,iva);

            psPago.setDouble(4,total);

            psPago.setString(
                    5,
                    cbMetodoPago.getSelectedItem().toString()
            );

            psPago.executeUpdate();

            
            // ACTUALIZAR ESTADO BICI
            

            String sqlUpdate =
                    "UPDATE bicicletas " +
                    "SET estado='Rentada' " +
                    "WHERE id_bicicleta=?";

            PreparedStatement psUpdate =
                    conexion.prepareStatement(sqlUpdate);

            psUpdate.setInt(1,idBicicleta);

            psUpdate.executeUpdate();

            conexion.commit();

            JOptionPane.showMessageDialog(
                    this,
                    "Renta registrada correctamente"
            );

            limpiarCampos();

            cargarRentas();

            cargarBicicletas();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }

    private void devolverBicicleta() {

        int fila =
                tablaRentas.getSelectedRow();

        if(fila == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione una renta"
            );

            return;
        }

        try {

            int idRenta =
                    Integer.parseInt(
                            modeloTabla.getValueAt(fila,0).toString()
                    );

            Connection conexion =
                    ConexionBD.conectar();

            conexion.setAutoCommit(false);

            
            // OBTENER DATOS RENTA
            

            String sqlRenta =
                    "SELECT * FROM rentas " +
                    "WHERE id_renta=?";

            PreparedStatement psRenta =
                    conexion.prepareStatement(sqlRenta);

            psRenta.setInt(1,idRenta);

            ResultSet rs =
                    psRenta.executeQuery();

            int idBicicleta = 0;

            Timestamp fechaProgramada = null;

            if(rs.next()) {

                idBicicleta =
                        rs.getInt("id_bicicleta");

                fechaProgramada =
                        rs.getTimestamp(
                                "fecha_devolucion_programada"
                        );
            }

            Timestamp fechaActual =
                    new Timestamp(
                            System.currentTimeMillis()
                    );

            double penalizacion = 0;

            
            // CALCULAR RETRASO
            

            if(fechaActual.after(fechaProgramada)) {

                long diferencia =
                        fechaActual.getTime()
                                - fechaProgramada.getTime();

                long horasRetraso =
                        diferencia / (1000 * 60 * 60);

                if(horasRetraso < 1) {

                    horasRetraso = 1;
                }

                penalizacion =
                        horasRetraso * 50;
            }

            
            // ACTUALIZAR RENTA
            

            String sqlUpdateRenta =
                    "UPDATE rentas SET " +
                    "fecha_devolucion_real=?, " +
                    "estado='Devuelta' " +
                    "WHERE id_renta=?";

            PreparedStatement psUpdateRenta =
                    conexion.prepareStatement(sqlUpdateRenta);

            psUpdateRenta.setTimestamp(
                    1,
                    fechaActual
            );

            psUpdateRenta.setInt(
                    2,
                    idRenta
            );

            psUpdateRenta.executeUpdate();

            
            // OBTENER TOTAL ACTUAL
            

            String sqlPago =
                    "SELECT total FROM pagos " +
                    "WHERE id_renta=?";

            PreparedStatement psPago =
                    conexion.prepareStatement(sqlPago);

            psPago.setInt(1,idRenta);

            ResultSet rsPago =
                    psPago.executeQuery();

            double totalActual = 0;

            if(rsPago.next()) {

                totalActual =
                        rsPago.getDouble("total");
            }

            double nuevoTotal =
                    totalActual + penalizacion;

            
            // ACTUALIZAR PAGO
            

            String sqlUpdatePago =
                    "UPDATE pagos SET " +
                    "penalizacion=?, " +
                    "total=? " +
                    "WHERE id_renta=?";

            PreparedStatement psUpdatePago =
                    conexion.prepareStatement(sqlUpdatePago);

            psUpdatePago.setDouble(
                    1,
                    penalizacion
            );

            psUpdatePago.setDouble(
                    2,
                    nuevoTotal
            );

            psUpdatePago.setInt(
                    3,
                    idRenta
            );

            psUpdatePago.executeUpdate();

            
            // LIBERAR BICICLETA
            

            String sqlBici =
                    "UPDATE bicicletas SET " +
                    "estado='Disponible' " +
                    "WHERE id_bicicleta=?";

            PreparedStatement psBici =
                    conexion.prepareStatement(sqlBici);

            psBici.setInt(1,idBicicleta);

            psBici.executeUpdate();

            conexion.commit();

            JOptionPane.showMessageDialog(
                    this,
                    "Devolución registrada\n" +
                    "Penalización: L "
                            + penalizacion
            );

            cargarRentas();

            cargarBicicletas();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }

    private void cargarRentas() {

        modeloTabla.setRowCount(0);

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT r.id_renta, " +
                    "c.nombre, " +
                    "b.codigo_bicicleta, " +
                    "r.horas_rentadas, " +
                    "p.total, " +
                    "r.estado, " +
                    "r.fecha_inicio, " +
                    "r.fecha_devolucion_programada " +
                    "FROM rentas r " +
                    "INNER JOIN clientes c " +
                    "ON r.id_cliente=c.id_cliente " +
                    "INNER JOIN bicicletas b " +
                    "ON r.id_bicicleta=b.id_bicicleta " +
                    "INNER JOIN pagos p " +
                    "ON r.id_renta=p.id_renta";

            Statement st =
                    conexion.createStatement();

            ResultSet rs =
                    st.executeQuery(sql);

            while(rs.next()) {

                Object[] fila = {

                        rs.getInt("id_renta"),
                        rs.getString("nombre"),
                        rs.getString("codigo_bicicleta"),
                        rs.getInt("horas_rentadas"),
                        rs.getDouble("total"),
                        rs.getString("estado"),
                        rs.getTimestamp("fecha_inicio"),
                        rs.getTimestamp("fecha_devolucion_programada")
                };

                modeloTabla.addRow(fila);
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage()
            );
        }
    }

    private void limpiarCampos() {

        txtHoras.setText("");

        txtSubtotal.setText("");

        txtIVA.setText("");

        txtTotal.setText("");
    }
}