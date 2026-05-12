package com.foodcore.view.auth;

import com.foodcore.controller.AuthController;
import com.foodcore.model.usuario.Rol;
import com.foodcore.model.usuario.Usuario;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final AuthController authController;

    private JTextField txtCorreo;
    private JPasswordField txtPassword;
    private JButton btnIngresar;
    private JLabel lblMensaje;

    public LoginFrame() {
        this.authController = new AuthController();
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        setTitle("FoodCore - Iniciar sesión");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 260);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel("FoodCore", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Correo:"), gbc);
        txtCorreo = new JTextField(20);
        gbc.gridx = 1;
        panel.add(txtCorreo, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Contraseña:"), gbc);
        txtPassword = new JPasswordField(20);
        gbc.gridx = 1;
        panel.add(txtPassword, gbc);

        btnIngresar = new JButton("Ingresar");
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(btnIngresar, gbc);

        lblMensaje = new JLabel("", SwingConstants.CENTER);
        lblMensaje.setForeground(Color.RED);
        gbc.gridy = 4;
        panel.add(lblMensaje, gbc);

        btnIngresar.addActionListener(e -> intentarLogin());
        txtPassword.addActionListener(e -> intentarLogin());

        add(panel);
    }

    private void intentarLogin() {
        String correo = txtCorreo.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (correo.isEmpty() || password.isEmpty()) {
            lblMensaje.setText("Por favor complete todos los campos.");
            return;
        }

        boolean exito = authController.login(correo, password);
        if (exito) {
            Usuario usuario = authController.getUsuarioActual();
            abrirDashboard(usuario);
            dispose();
        } else {
            lblMensaje.setText("Correo o contraseña incorrectos.");
            txtPassword.setText("");
        }
    }

    private void abrirDashboard(Usuario usuario) {
        // TODO: redirigir según el rol del usuario
        if (usuario.getRol() == Rol.JEFE) {
            // new JefeDashboard().setVisible(true);
        } else if (usuario.getRol() == Rol.ADMINISTRADOR) {
            // new AdminDashboard().setVisible(true);
        } else if (usuario.getRol() == Rol.MESERO) {
            // new MeseroDashboard().setVisible(true);
        }
        JOptionPane.showMessageDialog(null, "Bienvenido, " + usuario.getNombreCompleto());
    }
}
