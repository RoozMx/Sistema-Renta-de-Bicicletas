package Vistas;

import Conexion.ConexionBD;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginForm extends JFrame {

    private JTextField txtCorreo;
    private JPasswordField txtPassword;
    private JButton btnLogin;

    public LoginForm() {

        setTitle("Sistema de Bicicletas");
        setSize(450, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245,245,245));

        JLabel titulo = new JLabel(
                "SISTEMA DE BICICLETAS"
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBounds(70, 30, 320, 30);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(60, 100, 100, 25);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(60,130,300,35);

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setBounds(60,180,100,25);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(60,210,300,35);

        btnLogin = new JButton("INICIAR SESIÓN");

        btnLogin.setBounds(110,270,200,40);

        btnLogin.setBackground(
                new Color(33,150,243)
        );

        btnLogin.setForeground(Color.WHITE);

        panel.add(titulo);
        panel.add(lblCorreo);
        panel.add(txtCorreo);
        panel.add(lblPassword);
        panel.add(txtPassword);
        panel.add(btnLogin);

        add(panel);

        eventoLogin();
    }

    private void eventoLogin() {

        btnLogin.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                loginSistema();
            }
        });
    }

    private void loginSistema() {

        String correo = txtCorreo.getText();

        String password =
                String.valueOf(txtPassword.getPassword());

        try {

            Connection conexion =
                    ConexionBD.conectar();

            String sql =
                    "SELECT * FROM usuarios " +
                    "WHERE correo=? AND password_hash=? " +
                    "AND estado='Activo'";

            PreparedStatement ps =
                    conexion.prepareStatement(sql);

            ps.setString(1, correo);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Bienvenido"
                );

                Dashboard dashboard =
                        new Dashboard();

                dashboard.setVisible(true);

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Credenciales incorrectas"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }
}
