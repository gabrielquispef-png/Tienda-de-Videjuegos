package TiendaVideojuegos;
import java.sql.Date;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ClienteDAO clienteDAO = new ClienteDAO();
        VideojuegoDAO videojuegoDAO = new VideojuegoDAO();
        CompraDAO compraDAO = new CompraDAO();
        DetalleCompraDAO detalleDAO = new DetalleCompraDAO();

        int opcion;
        do {
            System.out.println("\n=== TIENDA DE VIDEOJUEGOS ===");
            System.out.println("1. Listar clientes");
            System.out.println("2. Agregar cliente");
            System.out.println("3. Listar videojuegos");
            System.out.println("4. Agregar videojuego");
            System.out.println("5. Registrar compra");
            System.out.println("6. Listar compras");
            System.out.println("7. Listar detalles de una compra");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.println("\n--- CLIENTES ---");
                    clienteDAO.listarClientes().forEach(System.out::println);
                    break;

                case 2:
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    System.out.print("Apellido: ");
                    String apellido = sc.nextLine();
                    System.out.print("Correo: ");
                    String correo = sc.nextLine();
                    System.out.print("Teléfono: ");
                    String telefono = sc.nextLine();

                    Cliente nuevoCliente = new Cliente(0, nombre, apellido, correo, telefono);
                    clienteDAO.insertarCliente(nuevoCliente);
                    break;

                case 3:
                    System.out.println("\n--- VIDEOJUEGOS ---");
                    videojuegoDAO.listarVideojuegos().forEach(System.out::println);
                    break;

                case 4:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine();
                    System.out.print("Género: ");
                    String genero = sc.nextLine();
                    System.out.print("Precio: ");
                    double precio = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Plataforma: ");
                    String plataforma = sc.nextLine();

                    Videojuego nuevoJuego = new Videojuego(0, titulo, genero, precio, plataforma);
                    videojuegoDAO.insertarVideojuego(nuevoJuego);
                    break;

                case 5:
                    System.out.print("ID Cliente: ");
                    int idCliente = sc.nextInt();
                    System.out.print("Total de la compra: ");
                    double total = sc.nextDouble();
                    sc.nextLine();

                    Compra nuevaCompra = new Compra(0, new Date(System.currentTimeMillis()), idCliente, total);
                    compraDAO.insertarCompra(nuevaCompra);

                    System.out.println("✅ Compra registrada. Ahora agrega un detalle:");
                    System.out.print("ID Compra: ");
                    int idCompra = sc.nextInt();
                    System.out.print("ID Videojuego: ");
                    int idVideojuego = sc.nextInt();
                    System.out.print("Cantidad: ");
                    int cantidad = sc.nextInt();
                    System.out.print("Subtotal: ");
                    double subtotal = sc.nextDouble();

                    DetalleCompra detalle = new DetalleCompra(0, idCompra, idVideojuego, cantidad, subtotal);
                    detalleDAO.insertarDetalle(detalle);
                    break;

                case 6:
                    System.out.println("\n--- COMPRAS ---");
                    compraDAO.listarCompras().forEach(System.out::println);
                    break;

                case 7:
                    System.out.print("Ingrese ID de la compra: ");
                    int idBuscar = sc.nextInt();
                    System.out.println("\n--- DETALLES DE COMPRA ---");
                    detalleDAO.listarDetallesPorCompra(idBuscar).forEach(System.out::println);
                    break;

                case 0:
                    System.out.println("👋 Saliendo del sistema...");
                    break;

                default:
                    System.out.println("❌ Opción inválida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}