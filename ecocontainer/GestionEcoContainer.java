package ecocontainer;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class GestionEcoContainer {

    private static Scanner scanner = new Scanner(System.in);
    private static SistemaGestionContainers sistema = new SistemaGestionContainers();

    public static void main(String[] args) {
        cargarDatosIniciales();

        int opcion;

        do {
            mostrarMenuPrincipal();
            opcion = leerEntero("Seleccione una opcion: ");

            try {
                switch (opcion) {
                    case 1:
                        menuClientes();
                        break;
                    case 2:
                        menuContainers();
                        break;
                    case 3:
                        menuAlquileres();
                        break;
                    case 4:
                        menuConsultasInformacion();
                        break;
                    case 0:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Opcion invalida.");
                        break;
                }
            } catch (SistemaException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();

        } while (opcion != 0);
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("========================================");
        System.out.println(" SISTEMA DE GESTION DE CONTAINERS");
        System.out.println("========================================");
        System.out.println("1. Gestion de clientes");
        System.out.println("2. Gestion de containers");
        System.out.println("3. Gestion de alquileres");
        System.out.println("4. Consultas e informacion");
        System.out.println("0. Salir");
        System.out.println("========================================");
    }

    // =========================
    // MENU CLIENTES
    // =========================

    private static void menuClientes() throws SistemaException {
        int opcion;

        do {
            System.out.println("========================================");
            System.out.println(" GESTION DE CLIENTES");
            System.out.println("========================================");
            System.out.println("1. Registrar cliente");
            System.out.println("2. Modificar cliente");
            System.out.println("3. Eliminar cliente");
            System.out.println("0. Volver al menu principal");
            System.out.println("========================================");

            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarCliente();
                    break;
                case 2:
                    modificarCliente();
                    break;
                case 3:
                    eliminarCliente();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

            System.out.println();

        } while (opcion != 0);
    }

    // =========================
    // MENU CONTAINERS
    // =========================

    private static void menuContainers() throws SistemaException {
        int opcion;

        do {
            System.out.println("========================================");
            System.out.println(" GESTION DE CONTAINERS");
            System.out.println("========================================");
            System.out.println("1. Registrar container");
            System.out.println("2. Modificar container");
            System.out.println("3. Eliminar container");
            System.out.println("4. Trasladar container a deposito");
            System.out.println("0. Volver al menu principal");
            System.out.println("========================================");

            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarContainer();
                    break;
                case 2:
                    modificarContainer();
                    break;
                case 3:
                    eliminarContainer();
                    break;
                case 4:
                    trasladarContainerDeposito();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

            System.out.println();

        } while (opcion != 0);
    }

    // =========================
    // MENU ALQUILERES
    // =========================

    private static void menuAlquileres() throws SistemaException {
        int opcion;

        do {
            System.out.println("========================================");
            System.out.println(" GESTION DE ALQUILERES");
            System.out.println("========================================");
            System.out.println("1. Registrar alquiler");
            System.out.println("2. Modificar alquiler");
            System.out.println("3. Eliminar alquiler");
            System.out.println("4. Renovar alquiler");
            System.out.println("5. Finalizar alquiler");
            System.out.println("0. Volver al menu principal");
            System.out.println("========================================");

            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    registrarAlquiler();
                    break;
                case 2:
                    modificarAlquiler();
                    break;
                case 3:
                    eliminarAlquiler();
                    break;
                case 4:
                    renovarAlquiler();
                    break;
                case 5:
                    finalizarAlquiler();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

            System.out.println();

        } while (opcion != 0);
    }


    // =========================
    // MENU CONSULTAS E INFORMACION
    // =========================

    private static void menuConsultasInformacion() {
        int opcion;

        do {
            System.out.println("========================================");
            System.out.println(" CONSULTAS E INFORMACION");
            System.out.println("========================================");
            System.out.println("1. Buscar informacion");
            System.out.println("2. Listar clientes");
            System.out.println("3. Listar containers");
            System.out.println("4. Consultar containers disponibles");
            System.out.println("5. Consultar stock");
            System.out.println("6. Listar alquileres activos");
            System.out.println("7. Listar alquileres finalizados");
            System.out.println("8. Consultar historial de alquileres");
            System.out.println("9. Consultar alquileres vencidos");
            System.out.println("10. Consultar alquileres proximos a vencer");
            System.out.println("11. Consultar historial de pagos");
            System.out.println("12. Consultar clientes morosos");
            System.out.println("0. Volver al menu principal");
            System.out.println("========================================");

            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    buscarInformacion();
                    break;
                case 2:
                    listarClientes();
                    break;
                case 3:
                    listarContainers();
                    break;
                case 4:
                    consultarContainersDisponibles();
                    break;
                case 5:
                    consultarStock();
                    break;
                case 6:
                    listarAlquileresActivos();
                    break;
                case 7:
                    listarAlquileresFinalizados();
                    break;
                case 8:
                    consultarHistorialAlquileres();
                    break;
                case 9:
                    consultarAlquileresVencidos();
                    break;
                case 10:
                    consultarAlquileresProximosAVencer();
                    break;
                case 11:
                    consultarHistorialPagos();
                    break;
                case 12:
                    consultarClientesMorosos();
                    break;
                case 0:
                    System.out.println("Volviendo al menu principal...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

            System.out.println();

        } while (opcion != 0);
    }

    // =========================
    // CLIENTES
    // =========================

    private static void registrarCliente() throws SistemaException {
        System.out.println("--- Registrar cliente ---");

        int idCliente = sistema.generarIdCliente();

        String nombre = leerTexto("Nombre: ");
        String dni = leerTexto("DNI: ");
        String telefono = leerTexto("Telefono: ");
        String direccion = leerTexto("Direccion: ");
        String estadoCuenta = "al dia";

        Cliente cliente = new Cliente(idCliente, nombre, dni, telefono, direccion, estadoCuenta);
        sistema.registrarCliente(cliente);

        System.out.println("Cliente registrado correctamente.");
        System.out.println("ID asignado automaticamente: " + idCliente);
        System.out.println("Estado inicial de cuenta: al dia");
    }

    private static void modificarCliente() throws SistemaException {
        System.out.println("--- Modificar cliente ---");

        int idCliente = leerEntero("ID cliente a modificar: ");
        Cliente cliente = sistema.buscarClientePorId(idCliente);

        if (cliente == null) {
            throw new SistemaException("No se encontro el cliente indicado.");
        }

        int opcion;

        do {
            System.out.println("Que dato desea modificar?");
            System.out.println("1. Nombre");
            System.out.println("2. Telefono");
            System.out.println("3. Direccion");
            System.out.println("0. Volver");

            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    String nombre = leerTexto("Nuevo nombre: ");
                    sistema.modificarCliente(idCliente, nombre, cliente.getTelefono(), cliente.getDireccion());
                    System.out.println("Nombre modificado correctamente.");
                    break;
                case 2:
                    String telefono = leerTexto("Nuevo telefono: ");
                    sistema.modificarCliente(idCliente, cliente.getNombre(), telefono, cliente.getDireccion());
                    System.out.println("Telefono modificado correctamente.");
                    break;
                case 3:
                    String direccion = leerTexto("Nueva direccion: ");
                    sistema.modificarCliente(idCliente, cliente.getNombre(), cliente.getTelefono(), direccion);
                    System.out.println("Direccion modificada correctamente.");
                    break;
                case 0:
                    System.out.println("Volviendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

        } while (opcion != 0);
    }

    private static void eliminarCliente() throws SistemaException {
        System.out.println("--- Eliminar cliente ---");

        int idCliente = leerEntero("ID cliente a eliminar: ");
        sistema.eliminarCliente(idCliente);

        System.out.println("Cliente eliminado correctamente.");
    }

    private static void listarClientes() {
        System.out.println("--- Listado de clientes ---");

        List<Cliente> clientes = sistema.listarClientes();

        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
        } else {
            for (Cliente cliente : clientes) {
                cliente.mostrarDatos();
                System.out.println("----------------------------------------");
            }
        }
    }

    // =========================
    // CONTAINERS
    // =========================

    private static void registrarContainer() throws SistemaException {
        System.out.println("--- Registrar container ---");

        int idContainer = sistema.generarIdContainer();
        String numero = leerTexto("Numero de container: ");
        String tipo = leerTexto("Tipo (deposito / oficina): ");
        double tamano = leerDouble("Tamano (6 o 12): ");
        String estado = "libre";
        String ubicacionActual = leerTexto("Ubicacion actual: ");

        Container container;

        if (tipo.equalsIgnoreCase("deposito")) {
            container = new ContainerDeposito(idContainer, numero, tamano, estado, ubicacionActual);
        } else if (tipo.equalsIgnoreCase("oficina")) {
            container = new ContainerOficina(idContainer, numero, tamano, estado, ubicacionActual);
        } else {
            throw new SistemaException("El tipo de container debe ser deposito u oficina.");
        }

        sistema.registrarContainer(container);

        System.out.println("Container registrado correctamente.");
        System.out.println("ID asignado automaticamente: " + idContainer);
    }

    private static void modificarContainer() throws SistemaException {
        System.out.println("--- Modificar container ---");

        int idContainer = leerEntero("ID container a modificar: ");
        Container container = sistema.buscarContainerPorId(idContainer);

        if (container == null) {
            throw new SistemaException("No se encontro el container indicado.");
        }

        int opcion;

        do {
            System.out.println("Que dato desea modificar?");
            System.out.println("1. Numero");
            System.out.println("2. Tipo");
            System.out.println("3. Tamano");
            System.out.println("4. Ubicacion actual");
            System.out.println("0. Volver");

            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    String numero = leerTexto("Nuevo numero: ");
                    sistema.modificarContainer(idContainer, numero, container.getTipo(), container.getTamano(), container.getUbicacionActual());
                    container = sistema.buscarContainerPorId(idContainer);
                    System.out.println("Numero modificado correctamente.");
                    break;
                case 2:
                    String tipo = leerTexto("Nuevo tipo (deposito / oficina): ");
                    sistema.modificarContainer(idContainer, container.getNumero(), tipo, container.getTamano(), container.getUbicacionActual());
                    container = sistema.buscarContainerPorId(idContainer);
                    System.out.println("Tipo modificado correctamente.");
                    break;
                case 3:
                    double tamano = leerDouble("Nuevo tamano (6 o 12): ");
                    sistema.modificarContainer(idContainer, container.getNumero(), container.getTipo(), tamano, container.getUbicacionActual());
                    container = sistema.buscarContainerPorId(idContainer);
                    System.out.println("Tamano modificado correctamente.");
                    break;
                case 4:
                    String ubicacion = leerTexto("Nueva ubicacion actual: ");
                    sistema.modificarContainer(idContainer, container.getNumero(), container.getTipo(), container.getTamano(), ubicacion);
                    container = sistema.buscarContainerPorId(idContainer);
                    System.out.println("Ubicacion modificada correctamente.");
                    break;
                case 0:
                    System.out.println("Volviendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

        } while (opcion != 0);
    }
    private static void eliminarContainer() throws SistemaException {
        System.out.println("--- Eliminar container ---");

        int idContainer = leerEntero("ID container a eliminar: ");
        sistema.eliminarContainer(idContainer);

        System.out.println("Container eliminado correctamente.");
    }

    private static void listarContainers() {
        System.out.println("--- Listado de containers ---");

        List<Container> containers = sistema.listarContainers();

        if (containers.isEmpty()) {
            System.out.println("No hay containers registrados.");
        } else {
            for (Container container : containers) {
                container.mostrarDatos();
                System.out.println("----------------------------------------");
            }
        }
    }

    private static void consultarContainersDisponibles() {
        System.out.println("--- Containers disponibles ---");

        List<Container> disponibles = sistema.obtenerContainersDisponibles();

        if (disponibles.isEmpty()) {
            System.out.println("No hay containers disponibles.");
        } else {
            for (Container container : disponibles) {
                container.mostrarDatos();
                System.out.println("----------------------------------------");
            }
        }
    }

    // =========================
    // ALQUILERES
    // =========================

    private static void registrarAlquiler() throws SistemaException {
        System.out.println("--- Registrar alquiler ---");

        int idAlquiler = sistema.generarIdAlquiler();

        String dniCliente = leerTexto("DNI del cliente: ");
        Cliente cliente = sistema.buscarClientePorDni(dniCliente);

        if (cliente == null) {
            throw new SistemaException("El cliente no se encuentra registrado.");
        }

        String tipoContainer = leerTexto("Tipo de container solicitado (deposito / oficina): ");
        double tamanoContainer = leerDouble("Tamano solicitado (6 o 12): ");

        List<Container> containersDisponibles = sistema.obtenerContainersDisponiblesPorTipoYTamano(tipoContainer, tamanoContainer);

        if (containersDisponibles.isEmpty()) {
            throw new SistemaException("No hay containers disponibles con el tipo y tamano solicitados.");
        }

        System.out.println();
        System.out.println("Containers disponibles para seleccionar:");
        System.out.println("----------------------------------------");

        for (Container container : containersDisponibles) {
            System.out.println("Numero: " + container.getNumero());
            System.out.println("Tipo: " + container.getTipo());
            System.out.println("Tamano: " + container.getTamano() + " metros");
            System.out.println("Estado: " + container.getEstado());
            System.out.println("Ubicacion actual: " + container.getUbicacionActual());
            System.out.println("----------------------------------------");
        }

        String numeroContainer = leerTexto("Ingrese el numero del container elegido: ");
        Container container = sistema.buscarContainerPorNumero(numeroContainer);

        if (container == null) {
            throw new SistemaException("El container seleccionado no existe.");
        }

        boolean containerValido = false;

        for (Container disponible : containersDisponibles) {
            if (disponible.getNumero().equalsIgnoreCase(numeroContainer)) {
                containerValido = true;
                break;
            }
        }

        if (!containerValido) {
            throw new SistemaException("El container seleccionado no corresponde al tipo, tamano o estado solicitado.");
        }

        LocalDate fechaInicio = leerFecha("Fecha de inicio (AAAA-MM-DD): ");
        LocalDate fechaFin = leerFecha("Fecha de fin (AAAA-MM-DD): ");
        String ubicacionInstalacion = leerTexto("Ubicacion de instalacion: ");
        double precioAlquiler = leerDouble("Precio alquiler mensual: ");
        double precioTraslado = leerDouble("Valor traslado: ");

        Alquiler alquiler = new Alquiler(
                idAlquiler,
                cliente,
                container,
                fechaInicio,
                fechaFin,
                precioAlquiler,
                precioTraslado,
                "pendiente",
                ubicacionInstalacion
        );

        int idPago = sistema.generarIdPago();

        Pago pagoInicial = new Pago(
                idPago,
                alquiler,
                LocalDate.now(),
                alquiler.getMontoTotal(),
                alquiler.getCantidadMeses(),
                "pendiente"
        );

        sistema.registrarAlquiler(alquiler, pagoInicial);

        System.out.println("Alquiler registrado correctamente.");
        System.out.println("ID de alquiler asignado automaticamente: " + idAlquiler);
        System.out.println("ID de pago inicial asignado automaticamente: " + idPago);
        System.out.println("Container seleccionado: " + container.getNumero());
        System.out.println("Cantidad de meses calculada: " + alquiler.getCantidadMeses());
        System.out.println("Monto total calculado automaticamente: $" + alquiler.getMontoTotal());
    }

    private static void modificarAlquiler() throws SistemaException {
        System.out.println("--- Modificar alquiler ---");

        int idAlquiler = leerEntero("ID alquiler a modificar: ");
        Alquiler alquiler = sistema.buscarAlquilerPorId(idAlquiler);

        if (alquiler == null) {
            throw new SistemaException("No se encontro el alquiler indicado.");
        }

        int opcion;

        do {
            System.out.println("Que dato desea modificar?");
            System.out.println("1. Cliente");
            System.out.println("2. Container");
            System.out.println("3. Fechas");
            System.out.println("4. Ubicacion de instalacion");
            System.out.println("5. Precio alquiler / traslado");
            System.out.println("6. Estado del alquiler");
            System.out.println("0. Volver");

            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {
                case 1:
                    String dni = leerTexto("DNI del nuevo cliente: ");
                    sistema.modificarClienteDeAlquiler(idAlquiler, dni);
                    System.out.println("Cliente del alquiler modificado correctamente.");
                    break;
                case 2:
                    consultarContainersDisponibles();
                    String numero = leerTexto("Numero del nuevo container: ");
                    sistema.modificarContainerDeAlquiler(idAlquiler, numero);
                    System.out.println("Container del alquiler modificado correctamente.");
                    break;
                case 3:
                    LocalDate fechaInicio = leerFecha("Nueva fecha de inicio (AAAA-MM-DD): ");
                    LocalDate fechaFin = leerFecha("Nueva fecha de fin (AAAA-MM-DD): ");
                    sistema.modificarFechasAlquiler(idAlquiler, fechaInicio, fechaFin);
                    System.out.println("Fechas modificadas correctamente.");
                    break;
                case 4:
                    String ubicacion = leerTexto("Nueva ubicacion de instalacion: ");
                    sistema.modificarUbicacionAlquiler(idAlquiler, ubicacion);
                    System.out.println("Ubicacion modificada correctamente.");
                    break;
                case 5:
                    double precioAlquiler = leerDouble("Nuevo precio alquiler mensual: ");
                    double precioTraslado = leerDouble("Nuevo precio traslado: ");
                    sistema.modificarPreciosAlquiler(idAlquiler, precioAlquiler, precioTraslado);
                    System.out.println("Precios modificados correctamente.");
                    break;
                case 6:
                    String nuevoEstado = leerTexto("Nuevo estado (activo / vencido / finalizado): ");
                    sistema.modificarEstadoAlquiler(idAlquiler, nuevoEstado);
                    System.out.println("Estado modificado correctamente.");
                    break;
                case 0:
                    System.out.println("Volviendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

        } while (opcion != 0);
    }

    private static void eliminarAlquiler() throws SistemaException {
        System.out.println("--- Eliminar alquiler ---");

        int idAlquiler = leerEntero("ID alquiler a eliminar: ");
        sistema.eliminarAlquiler(idAlquiler);

        System.out.println("Alquiler eliminado correctamente.");
    }

    private static void renovarAlquiler() throws SistemaException {
        System.out.println("--- Renovar alquiler ---");

        int idAlquiler = leerEntero("ID alquiler: ");
        Alquiler alquiler = sistema.buscarAlquilerPorId(idAlquiler);

        if (alquiler == null) {
            throw new SistemaException("No se encontro el alquiler indicado.");
        }

        int mesesARenovar = leerEntero("Cantidad de meses a renovar: ");
        double precioAlquilerMensual = leerDouble("Precio de alquiler mensual: ");

        double montoPago = precioAlquilerMensual * mesesARenovar;

        int idPago = sistema.generarIdPago();

        Pago pago = new Pago(
                idPago,
                alquiler,
                LocalDate.now(),
                montoPago,
                mesesARenovar,
                "pendiente"
        );

        sistema.renovarAlquiler(idAlquiler, pago, mesesARenovar, precioAlquilerMensual);

        System.out.println("Alquiler renovado correctamente.");
        System.out.println("ID de pago asignado automaticamente: " + idPago);
        System.out.println("Meses renovados: " + mesesARenovar);
        System.out.println("Precio mensual aplicado: $" + precioAlquilerMensual);
        System.out.println("Monto calculado automaticamente: $" + montoPago);
        System.out.println("Nueva fecha de vencimiento: " + alquiler.getFechaFin());
    }

    private static void finalizarAlquiler() throws SistemaException {
        System.out.println("--- Finalizar alquiler ---");

        int idAlquiler = leerEntero("ID alquiler: ");
        sistema.finalizarAlquiler(idAlquiler);

        System.out.println("Alquiler finalizado correctamente.");
        System.out.println("El container queda en estado a retirar.");
    }

    private static void listarAlquileresActivos() {
        System.out.println("--- Alquileres activos ---");

        List<Alquiler> activos = sistema.consultarAlquileresActivos();
        mostrarListaAlquileres(activos);
    }

    private static void listarAlquileresFinalizados() {
        System.out.println("--- Alquileres finalizados ---");

        List<Alquiler> finalizados = sistema.consultarAlquileresFinalizados();
        mostrarListaAlquileres(finalizados);
    }

    private static void consultarHistorialAlquileres() {
        System.out.println("--- Historial de alquileres ---");

        List<Alquiler> historial = sistema.consultarHistorialAlquileres();
        mostrarListaAlquileres(historial);
    }

    private static void consultarAlquileresVencidos() {
        System.out.println("--- Alquileres vencidos ---");

        List<Alquiler> vencidos = sistema.consultarAlquileresVencidos();
        mostrarListaAlquileres(vencidos);
    }

    private static void consultarAlquileresProximosAVencer() {
        System.out.println("--- Alquileres proximos a vencer ---");

        int dias = leerEntero("Cantidad de dias a consultar: ");
        List<Alquiler> proximos = sistema.consultarAlquileresProximosAVencer(dias);

        mostrarListaAlquileres(proximos);
    }

    // =========================
    // PAGOS
    // =========================

    private static void consultarHistorialPagos() {
        System.out.println("--- Historial de pagos ---");

        int idAlquiler = leerEntero("ID alquiler: ");
        List<Pago> historial = sistema.obtenerHistorialPagos(idAlquiler);

        if (historial.isEmpty()) {
            System.out.println("No hay pagos registrados para este alquiler.");
        } else {
            for (Pago pago : historial) {
                pago.mostrarDatos();
                System.out.println("----------------------------------------");
            }
        }
    }

    // =========================
    // CONSULTAS GENERALES
    // =========================

    private static void consultarClientesMorosos() {
        System.out.println("--- Clientes morosos ---");

        List<Cliente> morosos = sistema.obtenerClientesMorosos();

        if (morosos.isEmpty()) {
            System.out.println("No hay clientes morosos.");
        } else {
            for (Cliente cliente : morosos) {
                cliente.mostrarDatos();
                System.out.println("----------------------------------------");
            }
        }
    }

    private static void trasladarContainerDeposito() throws SistemaException {
        System.out.println("--- Trasladar container a deposito ---");

        List<Container> containersARetirar = sistema.obtenerContainersARetirar();

        if (containersARetirar.isEmpty()) {
            System.out.println("No hay containers en estado 'a retirar'.");
            return;
        }

        System.out.println("Containers pendientes de retiro:");
        System.out.println("----------------------------------------");

        for (Container container : containersARetirar) {
            System.out.println("Numero: " + container.getNumero());
            System.out.println("Tipo: " + container.getTipo());
            System.out.println("Tamano: " + container.getTamano() + " metros");
            System.out.println("Estado: " + container.getEstado());
            System.out.println("Ubicacion actual: " + container.getUbicacionActual());
            System.out.println("----------------------------------------");
        }

        String numeroContainer = leerTexto("Ingrese el numero del container trasladado al deposito: ");

        sistema.registrarTrasladoDepositoPorNumero(numeroContainer);

        System.out.println("Traslado registrado correctamente.");
        System.out.println("El container queda en deposito y estado libre.");
    }
    private static void buscarInformacion() {
        System.out.println("--- Buscar informacion ---");

        String datoBusqueda = leerTexto("Ingrese DNI, nombre o numero de container: ");
        sistema.buscarInformacion(datoBusqueda);
    }

    private static void consultarStock() {
        System.out.println("--- Consultar stock ---");
        sistema.consultarStock();
    }

    // =========================
    // METODOS AUXILIARES
    // =========================

    private static void mostrarListaAlquileres(List<Alquiler> alquileres) {
        if (alquileres.isEmpty()) {
            System.out.println("No hay alquileres para mostrar.");
        } else {
            for (Alquiler alquiler : alquileres) {
                alquiler.mostrarDatos();
                System.out.println("----------------------------------------");
            }
        }
    }

    private static void cargarDatosIniciales() {
        try {
            Cliente cliente1 = new Cliente(sistema.generarIdCliente(), "Juan Perez", "30111222", "2645000000", "San Juan Capital", "al dia");
            Cliente cliente2 = new Cliente(sistema.generarIdCliente(), "Empresa Minera SA", "30777888", "2645111111", "Rivadavia", "al dia");

            Container container1 = new ContainerDeposito(sistema.generarIdContainer(), "C001", 6, "libre", "deposito");
            Container container2 = new ContainerOficina(sistema.generarIdContainer(), "C002", 12, "libre", "deposito");

            sistema.registrarCliente(cliente1);
            sistema.registrarCliente(cliente2);
            sistema.registrarContainer(container1);
            sistema.registrarContainer(container2);

        } catch (SistemaException e) {
            System.out.println("No se pudieron cargar los datos iniciales.");
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero valido.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero valido.");
            }
        }
    }

    private static LocalDate leerFecha(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return LocalDate.parse(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Debe ingresar una fecha valida con formato AAAA-MM-DD.");
            }
        }
    }
}