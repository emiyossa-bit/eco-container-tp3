package ecocontainer;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SistemaGestionContainers {

    private List<Cliente> clientes;
    private List<Container> containers;
    private List<Alquiler> alquileres;
    private List<Pago> pagos;
    private int proximoIdCliente;
    private int proximoIdContainer;
    private int proximoIdAlquiler;
    private int proximoIdPago;

    public SistemaGestionContainers() {
        this.clientes = new ArrayList<>();
        this.containers = new ArrayList<>();
        this.alquileres = new ArrayList<>();
        this.pagos = new ArrayList<>();

        this.proximoIdCliente = 1;
        this.proximoIdContainer = 1;
        this.proximoIdAlquiler = 1;
        this.proximoIdPago = 1;
    }
    
    public int generarIdCliente() {
        return proximoIdCliente++;
    }

    public int generarIdContainer() {
        return proximoIdContainer++;
    }

    public int generarIdAlquiler() {
        return proximoIdAlquiler++;
    }

    public int generarIdPago() {
        return proximoIdPago++;
    }

    // =========================
    // GESTION DE CLIENTES
    // =========================

    public void registrarCliente(Cliente cliente) throws SistemaException {
        if (cliente.getIdCliente() <= 0) {
            throw new SistemaException("El ID del cliente debe ser mayor a cero.");
        }

        validarTextoObligatorio(cliente.getNombre(), "nombre");
        validarDocumento(cliente.getDni());
        validarTextoObligatorio(cliente.getTelefono(), "telefono");
        validarTextoObligatorio(cliente.getDireccion(), "direccion");
        validarEstadoCuenta(cliente.getEstadoCuenta());

        if (buscarClientePorId(cliente.getIdCliente()) != null) {
            throw new SistemaException("Ya existe un cliente registrado con ese ID.");
        }

        if (buscarClientePorDni(cliente.getDni()) != null) {
            throw new SistemaException("Ya existe un cliente registrado con ese DNI.");
        }

        clientes.add(cliente);
    }

    public void modificarCliente(int idCliente, String nombre, String telefono, String direccion) throws SistemaException {
        Cliente cliente = buscarClientePorId(idCliente);

        if (cliente == null) {
            throw new SistemaException("No se encontro el cliente indicado.");
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new SistemaException("El nombre no puede estar vacio.");
        }

        if (telefono == null || telefono.trim().isEmpty()) {
            throw new SistemaException("El telefono no puede estar vacio.");
        }

        if (direccion == null || direccion.trim().isEmpty()) {
            throw new SistemaException("La direccion no puede estar vacia.");
        }

        cliente.actualizarDatos(nombre, telefono, direccion);
    }
    public void eliminarCliente(int idCliente) throws SistemaException {
        Cliente cliente = buscarClientePorId(idCliente);

        if (cliente == null) {
            throw new SistemaException("No se encontro el cliente a eliminar.");
        }

        if (clienteTieneAlquileres(idCliente)) {
            throw new SistemaException("No se puede eliminar el cliente porque posee alquileres registrados.");
        }

        clientes.remove(cliente);
    }

    public Cliente buscarClientePorId(int idCliente) {
        for (Cliente cliente : clientes) {
            if (cliente.getIdCliente() == idCliente) {
                return cliente;
            }
        }

        return null;
    }

    public Cliente buscarClientePorDni(String dni) {
        for (Cliente cliente : clientes) {
            if (cliente.getDni().equalsIgnoreCase(dni)) {
                return cliente;
            }
        }

        return null;
    }

    public List<Cliente> listarClientes() {
        return clientes;
    }

    // =========================
    // GESTION DE CONTAINERS
    // =========================

    public void registrarContainer(Container container) throws SistemaException {
        if (container.getIdContainer() <= 0) {
            throw new SistemaException("El ID del container debe ser mayor a cero.");
        }

        validarTextoObligatorio(container.getNumero(), "numero de container");
        validarTipoContainer(container.getTipo());
        validarTamanoContainer(container.getTamano());
        validarEstadoContainer(container.getEstado());
        validarTextoObligatorio(container.getUbicacionActual(), "ubicacion actual");

        if (buscarContainerPorId(container.getIdContainer()) != null) {
            throw new SistemaException("Ya existe un container registrado con ese ID.");
        }

        if (buscarContainerPorNumero(container.getNumero()) != null) {
            throw new SistemaException("Ya existe un container registrado con ese numero.");
        }

        containers.add(container);
    }

        public void modificarContainer(int idContainer, String numero, String tipo, double tamano, String ubicacionActual) throws SistemaException {
        Container containerActual = buscarContainerPorId(idContainer);

        if (containerActual == null) {
            throw new SistemaException("No se encontro el container indicado.");
        }

        validarTextoObligatorio(numero, "numero de container");
        validarTipoContainer(tipo);
        validarTamanoContainer(tamano);
        validarTextoObligatorio(ubicacionActual, "ubicacion actual");

        if (existeNumeroContainerEnOtroId(numero, idContainer)) {
            throw new SistemaException("Ya existe otro container registrado con ese numero.");
        }

        Container containerActualizado = crearContainerSegunTipo(
                idContainer,
                numero,
                tipo,
                tamano,
                containerActual.getEstado(),
                ubicacionActual
        );

        for (int i = 0; i < containers.size(); i++) {
            if (containers.get(i).getIdContainer() == idContainer) {
                containers.set(i, containerActualizado);
                break;
            }
        }

        actualizarReferenciaContainerEnAlquileres(idContainer, containerActualizado);
    }

    public void eliminarContainer(int idContainer) throws SistemaException {
        Container container = buscarContainerPorId(idContainer);

        if (container == null) {
            throw new SistemaException("No se encontro el container a eliminar.");
        }

        if (containerTieneAlquileres(idContainer)) {
            throw new SistemaException("No se puede eliminar el container porque posee alquileres registrados.");
        }

        containers.remove(container);
    }

    public Container buscarContainerPorId(int idContainer) {
        for (Container container : containers) {
            if (container.getIdContainer() == idContainer) {
                return container;
            }
        }

        return null;
    }

    public Container buscarContainerPorNumero(String numero) {
        for (Container container : containers) {
            if (container.getNumero().equalsIgnoreCase(numero)) {
                return container;
            }
        }

        return null;
    }

    public List<Container> listarContainers() {
        return containers;
    }

    public List<Container> obtenerContainersDisponibles() {
        List<Container> disponibles = new ArrayList<>();

        for (Container container : containers) {
            if (container.getEstado().equalsIgnoreCase("libre")
                    || container.getEstado().equalsIgnoreCase("a retirar")) {
                disponibles.add(container);
            }
        }

        return disponibles;
    }

    public List<Container> obtenerContainersARetirar() {
        List<Container> containersARetirar = new ArrayList<>();

        for (Container container : containers) {
            if (container.getEstado().equalsIgnoreCase("a retirar")) {
                containersARetirar.add(container);
            }
        }

        return containersARetirar;
    }    
 
    public void registrarTrasladoDepositoPorNumero(String numeroContainer) throws SistemaException {
        if (numeroContainer == null || numeroContainer.trim().isEmpty()) {
            throw new SistemaException("Debe ingresar el numero del container.");
        }

        Container container = buscarContainerPorNumero(numeroContainer);

        if (container == null) {
            throw new SistemaException("No se encontro el container indicado.");
        }

        if (!container.getEstado().equalsIgnoreCase("a retirar")) {
            throw new SistemaException("Solo se pueden trasladar al deposito containers en estado 'a retirar'.");
        }

        container.actualizarUbicacion("deposito");
        container.actualizarEstado("libre");
    }    
    
    public List<Container> obtenerContainersDisponiblesPorTipoYTamano(String tipo, double tamano) throws SistemaException {
        validarTipoContainer(tipo);
        validarTamanoContainer(tamano);

        List<Container> disponibles = new ArrayList<>();

        for (Container container : containers) {
            boolean mismoTipo = container.getTipo().equalsIgnoreCase(tipo);
            boolean mismoTamano = container.getTamano() == tamano;
            boolean estadoDisponible = container.getEstado().equalsIgnoreCase("libre")
                    || container.getEstado().equalsIgnoreCase("a retirar");

            if (mismoTipo && mismoTamano && estadoDisponible) {
                disponibles.add(container);
            }
        }

        return disponibles;
    }    
    
    public void consultarStock() {
        System.out.println("Stock de containers");
        System.out.println("----------------------------------------");

        mostrarStockPorGrupo("deposito", 6);
        mostrarStockPorGrupo("oficina", 6);
        mostrarStockPorGrupo("deposito", 12);
        mostrarStockPorGrupo("oficina", 12);

        int totalDeposito = contarPorTipo("deposito");
        int totalOficina = contarPorTipo("oficina");

        System.out.println("----------------------------------------");
        System.out.println("Total containers deposito: " + totalDeposito);
        System.out.println("Total containers oficina: " + totalOficina);
        System.out.println("Total general de containers: " + containers.size());
    }

    private void mostrarStockPorGrupo(String tipo, double tamano) {
        int libres = 0;
        int alquilados = 0;
        int aRetirar = 0;
        int total = 0;

        for (Container container : containers) {
            if (container.getTipo().equalsIgnoreCase(tipo) && container.getTamano() == tamano) {
                total++;

                if (container.getEstado().equalsIgnoreCase("libre")) {
                    libres++;
                } else if (container.getEstado().equalsIgnoreCase("alquilado")) {
                    alquilados++;
                } else if (container.getEstado().equalsIgnoreCase("a retirar")) {
                    aRetirar++;
                }
            }
        }

        System.out.println("Containers de " + (int) tamano + " metros - " + tipo);
        System.out.println("Libres: " + libres);
        System.out.println("Alquilados: " + alquilados);
        System.out.println("A retirar: " + aRetirar);
        System.out.println("Total del grupo: " + total);
        System.out.println("----------------------------------------");
    }

    private int contarPorTipo(String tipo) {
        int total = 0;

        for (Container container : containers) {
            if (container.getTipo().equalsIgnoreCase(tipo)) {
                total++;
            }
        }

        return total;
    }
    // =========================
    // GESTION DE ALQUILERES
    // =========================

    public void registrarAlquiler(Alquiler alquiler, Pago pagoInicial) throws SistemaException {
        Cliente cliente = alquiler.getCliente();
        Container container = alquiler.getContainer();

        if (alquiler.getIdAlquiler() <= 0) {
            throw new SistemaException("El ID del alquiler debe ser mayor a cero.");
        }

        if (buscarAlquilerPorId(alquiler.getIdAlquiler()) != null) {
            throw new SistemaException("Ya existe un alquiler registrado con ese ID.");
        }

        if (buscarClientePorDni(cliente.getDni()) == null) {
            throw new SistemaException("El cliente no se encuentra registrado.");
        }

        if (buscarContainerPorNumero(container.getNumero()) == null) {
            throw new SistemaException("El container no se encuentra registrado.");
        }

        boolean containerDisponible = container.getEstado().equalsIgnoreCase("libre")
                || container.getEstado().equalsIgnoreCase("a retirar");

        if (!containerDisponible) {
            throw new SistemaException("El container no se encuentra disponible para alquilar.");
        }

        validarFechasAlquiler(alquiler.getFechaInicio(), alquiler.getFechaFin());
        validarEstadoAlquiler(alquiler.getEstado());
        validarTextoObligatorio(alquiler.getUbicacionInstalacion(), "ubicacion de instalacion");
        validarMeses(alquiler.getCantidadMeses());
        validarImporteMayorACero(alquiler.getPrecioAlquiler(), "precio del alquiler");
        validarImporteNoNegativo(alquiler.getPrecioTraslado(), "precio del traslado");

        if (pagoInicial.getIdPago() <= 0) {
            throw new SistemaException("El ID del pago debe ser mayor a cero.");
        }

        if (buscarPagoPorId(pagoInicial.getIdPago()) != null) {
            throw new SistemaException("Ya existe un pago registrado con ese ID.");
        }

        if (!pagoInicial.validarPago()) {
            throw new SistemaException("El pago inicial no es valido.");
        }

        alquiler.registrar();
        pagoInicial.registrarPago();

        container.actualizarEstado("alquilado");
        container.actualizarUbicacion(alquiler.getUbicacionInstalacion());

        alquileres.add(alquiler);
        pagos.add(pagoInicial);
    }

    public void modificarAlquiler(int idAlquiler, String nuevoEstado) throws SistemaException {
       modificarEstadoAlquiler(idAlquiler, nuevoEstado);
   }

    public void eliminarAlquiler(int idAlquiler) throws SistemaException {
        Alquiler alquiler = buscarAlquilerPorId(idAlquiler);

        if (alquiler == null) {
            throw new SistemaException("No se encontro el alquiler a eliminar.");
        }

        if (alquiler.getEstado().equalsIgnoreCase("activo")) {
            throw new SistemaException("No se puede eliminar un alquiler activo. Primero debe finalizarse.");
        }

        List<Pago> pagosAEliminar = new ArrayList<>();

        for (Pago pago : pagos) {
            if (pago.getAlquiler().getIdAlquiler() == idAlquiler) {
                pagosAEliminar.add(pago);
            }
        }

        pagos.removeAll(pagosAEliminar);
        alquileres.remove(alquiler);
    }

    public Alquiler buscarAlquilerPorId(int idAlquiler) {
        for (Alquiler alquiler : alquileres) {
            if (alquiler.getIdAlquiler() == idAlquiler) {
                return alquiler;
            }
        }

        return null;
    }

    public void renovarAlquiler(int idAlquiler, Pago pago, int mesesARenovar, double precioAlquilerMensual) throws SistemaException {
        Alquiler alquiler = buscarAlquilerPorId(idAlquiler);

        if (alquiler == null) {
            throw new SistemaException("No se encontro el alquiler indicado.");
        }

        if (alquiler.getEstado().equalsIgnoreCase("finalizado")) {
            throw new SistemaException("No se puede renovar un alquiler finalizado.");
        }

        if (mesesARenovar <= 0) {
            throw new SistemaException("La cantidad de meses debe ser mayor a cero.");
        }

        if (precioAlquilerMensual <= 0) {
            throw new SistemaException("El precio de alquiler mensual debe ser mayor a cero.");
        }

        double montoEsperado = precioAlquilerMensual * mesesARenovar;

        if (pago.getMontoTotal() != montoEsperado) {
            throw new SistemaException("El monto del pago no coincide con el precio mensual por los meses renovados.");
        }

        if (!pago.validarPago()) {
            throw new SistemaException("El pago de renovacion no es valido.");
        }

        alquiler.renovar(mesesARenovar, precioAlquilerMensual);
        pago.registrarPago();

        alquiler.getCliente().setEstadoCuenta("al dia");
        pagos.add(pago);
    }

    public void finalizarAlquiler(int idAlquiler) throws SistemaException {
        Alquiler alquiler = buscarAlquilerPorId(idAlquiler);

        if (alquiler == null) {
            throw new SistemaException("No se encontro el alquiler indicado.");
        }

        if (!alquiler.getEstado().equalsIgnoreCase("activo")
                && !alquiler.getEstado().equalsIgnoreCase("vencido")) {
            throw new SistemaException("Solo se puede finalizar un alquiler activo o vencido.");
        }

        alquiler.finalizar();
        alquiler.getContainer().actualizarEstado("a retirar");
    }

    public List<Alquiler> consultarAlquileresActivos() {
        List<Alquiler> activos = new ArrayList<>();

        for (Alquiler alquiler : alquileres) {
            if (alquiler.getEstado().equalsIgnoreCase("activo")) {
                activos.add(alquiler);
            }
        }

        return activos;
    }

    public List<Alquiler> consultarAlquileresFinalizados() {
        List<Alquiler> finalizados = new ArrayList<>();

        for (Alquiler alquiler : alquileres) {
            if (alquiler.getEstado().equalsIgnoreCase("finalizado")) {
                finalizados.add(alquiler);
            }
        }

        return finalizados;
    }

    public List<Alquiler> consultarHistorialAlquileres() {
        return alquileres;
    }

    public List<Alquiler> consultarAlquileresVencidos() {
        List<Alquiler> vencidos = new ArrayList<>();

        for (Alquiler alquiler : alquileres) {
            if (alquiler.verificarVencimiento()) {
                alquiler.modificarEstado("vencido");
                vencidos.add(alquiler);
            }
        }

        return vencidos;
    }

    public List<Alquiler> consultarAlquileresProximosAVencer(int dias) {
        List<Alquiler> proximos = new ArrayList<>();
        LocalDate fechaActual = LocalDate.now();
        LocalDate fechaLimite = fechaActual.plusDays(dias);

        for (Alquiler alquiler : alquileres) {
            boolean estaActivo = alquiler.getEstado().equalsIgnoreCase("activo");
            boolean venceDesdeHoy = !alquiler.getFechaFin().isBefore(fechaActual);
            boolean venceDentroDelRango = !alquiler.getFechaFin().isAfter(fechaLimite);

            if (estaActivo && venceDesdeHoy && venceDentroDelRango) {
                proximos.add(alquiler);
            }
        }

        return proximos;
    }
    
    
    public void modificarClienteDeAlquiler(int idAlquiler, String dniNuevoCliente) throws SistemaException {
        Alquiler alquiler = buscarAlquilerPorId(idAlquiler);

        if (alquiler == null) {
            throw new SistemaException("No se encontro el alquiler indicado.");
        }

        Cliente nuevoCliente = buscarClientePorDni(dniNuevoCliente);

        if (nuevoCliente == null) {
            throw new SistemaException("No se encontro el cliente indicado.");
        }

        alquiler.cambiarCliente(nuevoCliente);
    }

    public void modificarContainerDeAlquiler(int idAlquiler, String numeroNuevoContainer) throws SistemaException {
        Alquiler alquiler = buscarAlquilerPorId(idAlquiler);

        if (alquiler == null) {
            throw new SistemaException("No se encontro el alquiler indicado.");
        }

        Container nuevoContainer = buscarContainerPorNumero(numeroNuevoContainer);

        if (nuevoContainer == null) {
            throw new SistemaException("No se encontro el container indicado.");
        }

        if (!nuevoContainer.verificarDisponibilidad()) {
            throw new SistemaException("El container seleccionado no se encuentra disponible.");
        }

        Container containerAnterior = alquiler.getContainer();

        containerAnterior.actualizarEstado("libre");
        containerAnterior.actualizarUbicacion("deposito");

        alquiler.cambiarContainer(nuevoContainer);

        nuevoContainer.actualizarEstado("alquilado");
        nuevoContainer.actualizarUbicacion(alquiler.getUbicacionInstalacion());
    }

    public void modificarFechasAlquiler(int idAlquiler, LocalDate fechaInicio, LocalDate fechaFin) throws SistemaException {
        Alquiler alquiler = buscarAlquilerPorId(idAlquiler);

        if (alquiler == null) {
            throw new SistemaException("No se encontro el alquiler indicado.");
        }

        if (!fechaFin.isAfter(fechaInicio)) {
            throw new SistemaException("La fecha de fin debe ser posterior a la fecha de inicio.");
        }

        alquiler.actualizarFechas(fechaInicio, fechaFin);
    }

    public void modificarUbicacionAlquiler(int idAlquiler, String nuevaUbicacion) throws SistemaException {
        Alquiler alquiler = buscarAlquilerPorId(idAlquiler);

        if (alquiler == null) {
            throw new SistemaException("No se encontro el alquiler indicado.");
        }

        if (nuevaUbicacion == null || nuevaUbicacion.trim().isEmpty()) {
            throw new SistemaException("La ubicacion no puede estar vacia.");
        }

        alquiler.actualizarUbicacionInstalacion(nuevaUbicacion);
        alquiler.getContainer().actualizarUbicacion(nuevaUbicacion);
    }

    public void modificarPreciosAlquiler(int idAlquiler, double precioAlquiler, double precioTraslado) throws SistemaException {
        Alquiler alquiler = buscarAlquilerPorId(idAlquiler);

        if (alquiler == null) {
            throw new SistemaException("No se encontro el alquiler indicado.");
        }

        if (precioAlquiler <= 0) {
            throw new SistemaException("El precio del alquiler debe ser mayor a cero.");
        }

        if (precioTraslado < 0) {
            throw new SistemaException("El precio del traslado no puede ser negativo.");
        }

        alquiler.actualizarPrecios(precioAlquiler, precioTraslado);
    }

        public void modificarEstadoAlquiler(int idAlquiler, String nuevoEstado) throws SistemaException {
            Alquiler alquiler = buscarAlquilerPorId(idAlquiler);

            if (alquiler == null) {
                throw new SistemaException("No se encontro el alquiler indicado.");
            }

            validarTextoObligatorio(nuevoEstado, "estado del alquiler");

            String estadoNormalizado = normalizarTexto(nuevoEstado);

            if (!estadoNormalizado.equals("activo")
                    && !estadoNormalizado.equals("vencido")
                    && !estadoNormalizado.equals("finalizado")) {
                throw new SistemaException("El estado del alquiler debe ser activo, vencido o finalizado.");
            }

            alquiler.modificarEstado(estadoNormalizado);

            if (estadoNormalizado.equals("finalizado")) {
                alquiler.getContainer().actualizarEstado("a retirar");
            } else {
                alquiler.getContainer().actualizarEstado("alquilado");
                alquiler.getContainer().actualizarUbicacion(alquiler.getUbicacionInstalacion());
            }
        }

    // =========================
    // GESTION DE PAGOS
    // =========================

    public void registrarPago(Pago pago) throws SistemaException {
        Alquiler alquiler = pago.getAlquiler();

        if (pago.getIdPago() <= 0) {
            throw new SistemaException("El ID del pago debe ser mayor a cero.");
        }

        if (buscarPagoPorId(pago.getIdPago()) != null) {
            throw new SistemaException("Ya existe un pago registrado con ese ID.");
        }

        if (buscarAlquilerPorId(alquiler.getIdAlquiler()) == null) {
            throw new SistemaException("El alquiler asociado al pago no se encuentra registrado.");
        }

        if (!pago.validarPago()) {
            throw new SistemaException("El pago ingresado no es valido.");
        }

        pago.registrarPago();
        pagos.add(pago);
    }

    public List<Pago> obtenerHistorialPagos(int idAlquiler) {
        List<Pago> historial = new ArrayList<>();

        for (Pago pago : pagos) {
            if (pago.getAlquiler().getIdAlquiler() == idAlquiler) {
                historial.add(pago);
            }
        }

        return historial;
    }

    public void mostrarHistorialPagos(int idAlquiler) {
        List<Pago> historial = obtenerHistorialPagos(idAlquiler);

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
    // TRASLADO AL DEPOSITO
    // =========================

    public void registrarTrasladoDeposito(int idContainer) throws SistemaException {
        Container container = buscarContainerPorId(idContainer);

        if (container == null) {
            throw new SistemaException("No se encontro el container indicado.");
        }

        if (!container.getEstado().equalsIgnoreCase("a retirar")) {
            throw new SistemaException("Solo se puede trasladar al deposito un container en estado a retirar.");
        }

        container.actualizarUbicacion("deposito");
        container.actualizarEstado("libre");
    }

    // =========================
    // BUSQUEDAS Y CONSULTAS
    // =========================

    public void buscarInformacion(String datoBusqueda) {
        boolean encontroInformacion = false;

        for (Cliente cliente : clientes) {
            if (cliente.getDni().equalsIgnoreCase(datoBusqueda)
                    || cliente.getNombre().equalsIgnoreCase(datoBusqueda)) {

                cliente.mostrarDatos();
                encontroInformacion = true;

                for (Alquiler alquiler : alquileres) {
                    if (alquiler.getCliente().getDni().equalsIgnoreCase(cliente.getDni())) {
                        System.out.println("----------------------------------------");
                        alquiler.mostrarDatos();
                        System.out.println("Historial de pagos:");
                        mostrarHistorialPagos(alquiler.getIdAlquiler());
                    }
                }
            }
        }

        for (Container container : containers) {
            if (container.getNumero().equalsIgnoreCase(datoBusqueda)) {
                container.mostrarDatos();
                encontroInformacion = true;

                for (Alquiler alquiler : alquileres) {
                    if (alquiler.getContainer().getNumero().equalsIgnoreCase(container.getNumero())) {
                        System.out.println("----------------------------------------");
                        alquiler.mostrarDatos();
                        System.out.println("Historial de pagos:");
                        mostrarHistorialPagos(alquiler.getIdAlquiler());
                    }
                }
            }
        }

        if (!encontroInformacion) {
            System.out.println("No se encontraron resultados para la busqueda indicada.");
        }
    }

    public List<Cliente> obtenerClientesMorosos() {
        List<Cliente> morosos = new ArrayList<>();

        for (Cliente cliente : clientes) {
            if (cliente.esMoroso()) {
                morosos.add(cliente);
            }
        }

        for (Alquiler alquiler : alquileres) {
            if (alquiler.verificarVencimiento()) {
                Cliente cliente = alquiler.getCliente();
                cliente.setEstadoCuenta("moroso");

                if (!morosos.contains(cliente)) {
                    morosos.add(cliente);
                }
            }
        }

        return morosos;
    }

    // =========================
    // VALIDACIONES INTERNAS
    // =========================

    private boolean clienteTieneAlquileres(int idCliente) {
        for (Alquiler alquiler : alquileres) {
            if (alquiler.getCliente().getIdCliente() == idCliente) {
                return true;
            }
        }

        return false;
    }

    private boolean containerTieneAlquileres(int idContainer) {
        for (Alquiler alquiler : alquileres) {
            if (alquiler.getContainer().getIdContainer() == idContainer) {
                return true;
            }
        }

        return false;
    }
    // =========================
// VALIDACIONES GENERALES
// =========================

private void validarTextoObligatorio(String valor, String nombreCampo) throws SistemaException {
    if (valor == null || valor.trim().isEmpty()) {
        throw new SistemaException("El campo " + nombreCampo + " es obligatorio.");
    }
}

private String normalizarTexto(String valor) {
    return valor.trim().toLowerCase().replace("á", "a").replace("é", "e")
            .replace("í", "i").replace("ó", "o").replace("ú", "u");
}

private void validarDocumento(String dni) throws SistemaException {
    validarTextoObligatorio(dni, "DNI");

    if (!dni.matches("\\d{7,11}")) {
        throw new SistemaException("El DNI/CUIT debe contener solo numeros y tener entre 7 y 11 digitos.");
    }
}

private void validarEstadoCuenta(String estadoCuenta) throws SistemaException {
    validarTextoObligatorio(estadoCuenta, "estado de cuenta");

    String estado = normalizarTexto(estadoCuenta);

    if (!estado.equals("al dia") && !estado.equals("moroso")) {
        throw new SistemaException("El estado de cuenta debe ser 'al dia' o 'moroso'.");
    }
}

private void validarTipoContainer(String tipo) throws SistemaException {
    validarTextoObligatorio(tipo, "tipo de container");

    String tipoNormalizado = normalizarTexto(tipo);

    if (!tipoNormalizado.equals("deposito") && !tipoNormalizado.equals("oficina")) {
        throw new SistemaException("El tipo de container debe ser 'deposito' u 'oficina'.");
    }
}

private void validarTamanoContainer(double tamano) throws SistemaException {
    if (tamano != 6 && tamano != 12) {
        throw new SistemaException("El tamano del container debe ser 6 o 12 metros.");
    }
}

private void validarEstadoContainer(String estado) throws SistemaException {
    validarTextoObligatorio(estado, "estado del container");

    String estadoNormalizado = normalizarTexto(estado);

    if (!estadoNormalizado.equals("libre")
            && !estadoNormalizado.equals("alquilado")
            && !estadoNormalizado.equals("a retirar")) {
        throw new SistemaException("El estado del container debe ser 'libre', 'alquilado' o 'a retirar'.");
    }
}

private void validarEstadoAlquiler(String estado) throws SistemaException {
    validarTextoObligatorio(estado, "estado del alquiler");

    String estadoNormalizado = normalizarTexto(estado);

    if (!estadoNormalizado.equals("pendiente")
            && !estadoNormalizado.equals("activo")
            && !estadoNormalizado.equals("vencido")
            && !estadoNormalizado.equals("finalizado")) {
        throw new SistemaException("El estado del alquiler debe ser 'pendiente', 'activo', 'vencido' o 'finalizado'.");
    }
}

private void validarFechasAlquiler(LocalDate fechaInicio, LocalDate fechaFin) throws SistemaException {
    if (fechaInicio == null || fechaFin == null) {
        throw new SistemaException("Las fechas del alquiler son obligatorias.");
    }

    if (!fechaFin.isAfter(fechaInicio)) {
        throw new SistemaException("La fecha de fin debe ser posterior a la fecha de inicio.");
    }
}

private void validarImporteMayorACero(double importe, String nombreCampo) throws SistemaException {
    if (importe <= 0) {
        throw new SistemaException("El campo " + nombreCampo + " debe ser mayor a cero.");
    }
}

private void validarImporteNoNegativo(double importe, String nombreCampo) throws SistemaException {
    if (importe < 0) {
        throw new SistemaException("El campo " + nombreCampo + " no puede ser negativo.");
    }
}

private void validarMeses(int meses) throws SistemaException {
    if (meses <= 0) {
        throw new SistemaException("La cantidad de meses debe ser mayor a cero.");
    }
}

public Pago buscarPagoPorId(int idPago) {
    for (Pago pago : pagos) {
        if (pago.getIdPago() == idPago) {
            return pago;
        }
    }

    return null;
}

private boolean existeNumeroContainerEnOtroId(String numero, int idContainer) {
    for (Container container : containers) {
        if (container.getNumero().equalsIgnoreCase(numero)
                && container.getIdContainer() != idContainer) {
            return true;
        }
    }

    return false;
}
private Container crearContainerSegunTipo(int idContainer, String numero, String tipo, double tamano, String estado, String ubicacionActual) throws SistemaException {
    validarTipoContainer(tipo);

    String tipoNormalizado = normalizarTexto(tipo);

    if (tipoNormalizado.equals("deposito")) {
        return new ContainerDeposito(idContainer, numero, tamano, estado, ubicacionActual);
    }

    if (tipoNormalizado.equals("oficina")) {
        return new ContainerOficina(idContainer, numero, tamano, estado, ubicacionActual);
    }

    throw new SistemaException("El tipo de container debe ser deposito u oficina.");
}

private void actualizarReferenciaContainerEnAlquileres(int idContainer, Container containerActualizado) {
    for (Alquiler alquiler : alquileres) {
        if (alquiler.getContainer().getIdContainer() == idContainer) {
            alquiler.cambiarContainer(containerActualizado);
        }
    }
}
}