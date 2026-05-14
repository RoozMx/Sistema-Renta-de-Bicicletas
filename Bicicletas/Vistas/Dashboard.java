package Vistas;

import javax.swing.*;

import java.awt.*;

public class Dashboard extends JFrame {

    private JPanel menu;

    private JPanel contenido;

    public Dashboard() {

        setTitle("Sistema de Renta de Bicicletas");

        setSize(1400,800);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(null);

        iniciarComponentes();
    }

    private void iniciarComponentes() {

        // =========================
        // PANEL MENÚ LATERAL
        // =========================

        menu = new JPanel();

        menu.setLayout(null);

        menu.setBackground(
                new Color(44,62,80)
        );

        menu.setBounds(0,0,250,800);

        add(menu);

        // =========================
        // TÍTULO
        // =========================

        JLabel titulo =
                new JLabel("BIKE RENT SYSTEM");

        titulo.setForeground(Color.WHITE);

        titulo.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        titulo.setBounds(20,30,220,30);

        menu.add(titulo);

        // =========================
        // BOTONES MENÚ
        // =========================

        JButton btnInicio =
                crearBotonMenu("Inicio");

        btnInicio.setBounds(20,100,210,45);

        menu.add(btnInicio);

        JButton btnClientes =
                crearBotonMenu("Clientes");

        btnClientes.setBounds(20,160,210,45);

        menu.add(btnClientes);

        JButton btnBicicletas =
                crearBotonMenu("Bicicletas");

        btnBicicletas.setBounds(20,220,210,45);

        menu.add(btnBicicletas);

        JButton btnRentas =
                crearBotonMenu("Rentas");

        btnRentas.setBounds(20,280,210,45);

        menu.add(btnRentas);

        JButton btnPagos =
                crearBotonMenu("Pagos");

        btnPagos.setBounds(20,340,210,45);

        menu.add(btnPagos);

        JButton btnMantenimientos =
                crearBotonMenu("Mantenimientos");

        btnMantenimientos.setBounds(20,400,210,45);

        menu.add(btnMantenimientos);

        JButton btnIncidencias =
                crearBotonMenu("Incidencias");

        btnIncidencias.setBounds(20,460,210,45);

        menu.add(btnIncidencias);

        JButton btnCerrarSesion =
                crearBotonMenu("Cerrar Sesión");

        btnCerrarSesion.setBounds(20,680,210,45);

        menu.add(btnCerrarSesion);

        // =========================
        // PANEL CONTENIDO
        // =========================

        contenido = new JPanel();

        contenido.setLayout(null);

        contenido.setBackground(
                new Color(236,240,241)
        );

        contenido.setBounds(250,0,1150,800);

        add(contenido);

        // =========================
        // PANTALLA INICIO
        // =========================

        mostrarInicio();

        // =========================
        // EVENTOS BOTONES
        // =========================

        btnInicio.addActionListener(e -> {

            mostrarInicio();
        });

        btnClientes.addActionListener(e -> {

            cambiarPanel(
                    new PanelClientes()
            );
        });

        btnBicicletas.addActionListener(e -> {

            cambiarPanel(
                    new PanelBicicletas()
            );
        });

        btnRentas.addActionListener(e -> {

            cambiarPanel(
                    new PanelRentas()
            );
        });

        btnPagos.addActionListener(e -> {

            cambiarPanel(
                    new PanelPagos()
            );
        });

        btnMantenimientos.addActionListener(e -> {

            cambiarPanel(
                    new PanelMantenimientos()
            );
        });

        btnIncidencias.addActionListener(e -> {

            cambiarPanel(
                    new PanelIncidencias()
            );
        });

        btnCerrarSesion.addActionListener(e -> {

            dispose();

            new LoginForm().setVisible(true);
        });
    }

    // =========================
    // MÉTODO CAMBIAR PANEL
    // =========================

    private void cambiarPanel(JPanel panel) {

        contenido.removeAll();

        panel.setBounds(0,0,1150,800);

        contenido.add(panel);

        contenido.repaint();

        contenido.revalidate();
    }

    // =========================
    // PANTALLA INICIO
    // =========================

    private void mostrarInicio() {

        contenido.removeAll();

        // =========================
        // TÍTULO
        // =========================

        JLabel bienvenida =
                new JLabel(
                        "Bienvenido al Sistema de Renta de Bicicletas"
                );

        bienvenida.setFont(
                new Font("Arial", Font.BOLD, 28)
        );

        bienvenida.setBounds(180,50,800,40);

        contenido.add(bienvenida);

        // =========================
        // TARJETA CLIENTES
        // =========================

        JPanel cardClientes =
                crearCard(
                        "CLIENTES",
                        "Gestión de clientes registrados"
                );

        cardClientes.setBounds(100,180,250,150);

        contenido.add(cardClientes);

        // =========================
        // TARJETA BICICLETAS
        // =========================

        JPanel cardBicis =
                crearCard(
                        "BICICLETAS",
                        "Inventario y estados"
                );

        cardBicis.setBounds(430,180,250,150);

        contenido.add(cardBicis);

        // =========================
        // TARJETA RENTAS
        // =========================

        JPanel cardRentas =
                crearCard(
                        "RENTAS",
                        "Control de préstamos"
                );

        cardRentas.setBounds(760,180,250,150);

        contenido.add(cardRentas);

        // =========================
        // TARJETA PAGOS
        // =========================

        JPanel cardPagos =
                crearCard(
                        "PAGOS",
                        "Historial de pagos"
                );

        cardPagos.setBounds(100,400,250,150);

        contenido.add(cardPagos);

        // =========================
        // TARJETA MANTENIMIENTOS
        // =========================

        JPanel cardMantenimientos =
                crearCard(
                        "MANTENIMIENTOS",
                        "Control técnico bicicletas"
                );

        cardMantenimientos.setBounds(430,400,250,150);

        contenido.add(cardMantenimientos);

        // =========================
        // TARJETA INCIDENCIAS
        // =========================

        JPanel cardIncidencias =
                crearCard(
                        "INCIDENCIAS",
                        "Daños y accidentes"
                );

        cardIncidencias.setBounds(760,400,250,150);

        contenido.add(cardIncidencias);

        contenido.repaint();

        contenido.revalidate();
    }

    // =========================
    // CREAR TARJETAS
    // =========================

    private JPanel crearCard(
            String titulo,
            String descripcion
    ) {

        JPanel panel =
                new JPanel();

        panel.setLayout(null);

        panel.setBackground(Color.WHITE);

        panel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(200,200,200)
                )
        );

        JLabel lblTitulo =
                new JLabel(titulo);

        lblTitulo.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        lblTitulo.setBounds(20,25,200,30);

        panel.add(lblTitulo);

        JLabel lblDescripcion =
                new JLabel(
                        "<html><center>"
                                + descripcion
                                + "</center></html>"
                );

        lblDescripcion.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        lblDescripcion.setBounds(20,70,200,40);

        panel.add(lblDescripcion);

        return panel;
    }

    // =========================
    // CREAR BOTONES MENÚ
    // =========================

    private JButton crearBotonMenu(String texto) {

        JButton boton =
                new JButton(texto);

        boton.setBackground(
                new Color(52,73,94)
        );

        boton.setForeground(Color.WHITE);

        boton.setFocusPainted(false);

        boton.setBorderPainted(false);

        boton.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        return boton;
    }
}