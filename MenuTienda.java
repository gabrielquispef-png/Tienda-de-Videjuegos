package TiendaVideojuegos;

import javax.swing.*;
import java.awt.event.*;
import java.sql.Date;

public class MenuTienda extends JFrame {

    private ClienteDAO clienteDAO = new ClienteDAO();
    private VideojuegoDAO videojuegoDAO = new VideojuegoDAO();
    private CompraDAO compraDAO = new CompraDAO();
    private DetalleCompraDAO detalleDAO = new DetalleCompraDAO();

    public MenuTienda() {
        setTitle("Tienda de Videojuegos");
        setSize(450, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel titulo = new JLabel("Menú Principal");
        titulo.setBounds(170, 20, 200, 30);
        add(titulo);

        JButton btnClientes = new JButton("Listar Clientes");
        btnClientes.setBounds(120, 60, 200, 30);
        add(btnClientes);

        JButton btnAgregarCliente = new JButton("Agregar Cliente");
        btnAgregarCliente.setBounds(120, 100, 200, 30);
        add(btnAgregarCliente);

        JButton btnVideojuegos = new JButton("Listar Videojuegos");
        btnVideojuegos.setBounds(120, 140, 200, 30);
        add(btnVideojuegos);

        JButton btnAgregarJuego = new JButton("Agregar Videojuego");
        btnAgregarJuego.setBounds(120, 180, 200, 30);
        add(btnAgregarJuego);

        JButton btnCompra = new JButton("Registrar Compra");
        btnCompra.setBounds(120, 220, 200, 30);
        add(btnCompra);

        JButton btnSalir = new JButton("Salir");
        btnSalir.setBounds(120, 260, 200, 30);
        add(btnSalir);

        // === ACCIONES ===

        // Listar clientes
        btnClientes.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("--- CLIENTES ---\n");
            clienteDAO.listarClientes().forEach(c -> sb.append(c).append("\n"));
            JOptionPane.showMessageDialog(this, sb.toString());
        });

        // Agregar cliente
        btnAgregarCliente.addActionListener(e -> {
            JTextField nombreField = new JTextField();
            JTextField apellidoField = new JTextField();
            JTextField correoField = new JTextField();
            JTextField telefonoField = new JTextField();

            Object[] campos = {
                    "Nombre:", nombreField,
                    "Apellido:", apellidoField,
                    "Correo:", correoField,
                    "Teléfono:", telefonoField
            };

            int opcion = JOptionPane.showConfirmDialog(this, campos, "Agregar Cliente", JOptionPane.OK_CANCEL_OPTION);

            if (opcion == JOptionPane.OK_OPTION) {
                Cliente nuevo = new Cliente(0,
                        nombreField.getText(),
                        apellidoField.getText(),
                        correoField.getText(),
                        telefonoField.getText()
                );
                clienteDAO.insertarCliente(nuevo);
                JOptionPane.showMessageDialog(this, "✅ Cliente agregado correctamente.");
            }
        });

        // Listar videojuegos
        btnVideojuegos.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("--- VIDEOJUEGOS ---\n");
            videojuegoDAO.listarVideojuegos().forEach(v -> sb.append(v).append("\n"));
            JOptionPane.showMessageDialog(this, sb.toString());
        });

        // Agregar videojuego
        btnAgregarJuego.addActionListener(e -> {
            JTextField tituloField = new JTextField();
            JTextField generoField = new JTextField();
            JTextField precioField = new JTextField();
            JTextField plataformaField = new JTextField();

            Object[] campos = {
                    "Título:", tituloField,
                    "Género:", generoField,
                    "Precio:", precioField,
                    "Plataforma:", plataformaField
            };

            int opcion = JOptionPane.showConfirmDialog(this, campos, "Agregar Videojuego", JOptionPane.OK_CANCEL_OPTION);

            if (opcion == JOptionPane.OK_OPTION) {
                try {
                    double precio = Double.parseDouble(precioField.getText());
                    if (plataformaField.getText().length() > 50) {
                        JOptionPane.showMessageDialog(this, "❌ La plataforma excede el límite de 50 caracteres.");
                        return;
                    }
                    Videojuego nuevo = new Videojuego(0,
                            tituloField.getText(),
                            generoField.getText(),
                            precio,
                            plataformaField.getText()
                    );
                    videojuegoDAO.insertarVideojuego(nuevo);
                    JOptionPane.showMessageDialog(this, "✅ Videojuego agregado correctamente.");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "❌ Precio inválido.");
                }
            }
        });

        // Registrar compra
        btnCompra.addActionListener(e -> {
            JTextField idClienteField = new JTextField();
            JTextField totalField = new JTextField();

            Object[] camposCompra = {
                    "ID Cliente:", idClienteField,
                    "Total:", totalField
            };

            int opcionCompra = JOptionPane.showConfirmDialog(this, camposCompra, "Registrar Compra", JOptionPane.OK_CANCEL_OPTION);

            if (opcionCompra == JOptionPane.OK_OPTION) {
                try {
                    int idCliente = Integer.parseInt(idClienteField.getText());
                    double total = Double.parseDouble(totalField.getText());

                    boolean clienteExiste = clienteDAO.listarClientes()
                            .stream()
                            .anyMatch(c -> c.getIdCliente() == idCliente);

                    if (!clienteExiste) {
                        JOptionPane.showMessageDialog(this, "❌ El cliente no existe.");
                        return;
                    }

                    Compra nuevaCompra = new Compra(0, new Date(System.currentTimeMillis()), idCliente, total);
                    compraDAO.insertarCompra(nuevaCompra);

                    // Detalle
                    JTextField idCompraField = new JTextField();
                    JTextField idVideojuegoField = new JTextField();
                    JTextField cantidadField = new JTextField();
                    JTextField subtotalField = new JTextField();

                    Object[] camposDetalle = {
                            "ID Compra:", idCompraField,
                            "ID Videojuego:", idVideojuegoField,
                            "Cantidad:", cantidadField,
                            "Subtotal:", subtotalField
                    };

                    int opcionDetalle = JOptionPane.showConfirmDialog(this, camposDetalle, "Agregar Detalle", JOptionPane.OK_CANCEL_OPTION);

                    if (opcionDetalle == JOptionPane.OK_OPTION) {
                        int idCompra = Integer.parseInt(idCompraField.getText());
                        int idVideojuego = Integer.parseInt(idVideojuegoField.getText());
                        int cantidad = Integer.parseInt(cantidadField.getText());
                        double subtotal = Double.parseDouble(subtotalField.getText());

                        boolean juegoExiste = videojuegoDAO.listarVideojuegos()
                                .stream()
                                .anyMatch(v -> v.getIdVideojuego() == idVideojuego);

                        if (!juegoExiste) {
                            JOptionPane.showMessageDialog(this, "❌ El videojuego no existe.");
                            return;
                        }

                        DetalleCompra detalle = new DetalleCompra(0, idCompra, idVideojuego, cantidad, subtotal);
                        detalleDAO.insertarDetalle(detalle);
                        JOptionPane.showMessageDialog(this, "✅ Compra registrada con detalle.");
                    }

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "❌ Datos inválidos.");
                }
            }
        });

        // Salir
        btnSalir.addActionListener(e -> System.exit(0));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new MenuTienda().setVisible(true);
        });
    }
}