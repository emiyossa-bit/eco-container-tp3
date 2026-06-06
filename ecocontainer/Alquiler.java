package ecocontainer;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Alquiler {

    private int idAlquiler;
    private Cliente cliente;
    private Container container;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private int cantidadMeses;
    private double precioAlquiler;
    private double precioTraslado;
    private double montoTotal;
    private String estado;
    private String ubicacionInstalacion;

    public Alquiler(int idAlquiler, Cliente cliente, Container container, LocalDate fechaInicio,
            LocalDate fechaFin, double precioAlquiler, double precioTraslado,
            String estado, String ubicacionInstalacion) {

        this.idAlquiler = idAlquiler;
        this.cliente = cliente;
        this.container = container;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.precioAlquiler = precioAlquiler;
        this.precioTraslado = precioTraslado;
        this.estado = estado;
        this.ubicacionInstalacion = ubicacionInstalacion;

        this.cantidadMeses = calcularCantidadMeses();
        this.montoTotal = calcularMontoTotal();
    }

    public int getIdAlquiler() {
        return idAlquiler;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Container getContainer() {
        return container;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public int getCantidadMeses() {
        return cantidadMeses;
    }

    public double getPrecioAlquiler() {
        return precioAlquiler;
    }

    public double getPrecioTraslado() {
        return precioTraslado;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public String getEstado() {
        return estado;
    }

    public String getUbicacionInstalacion() {
        return ubicacionInstalacion;
    }

    public int calcularCantidadMeses() {
        long meses = ChronoUnit.MONTHS.between(fechaInicio, fechaFin);

        if (meses <= 0) {
            return 0;
        }

        return (int) meses;
    }

    public double calcularMontoTotal() {
        return (precioAlquiler * cantidadMeses) + precioTraslado;
    }

    public void registrar() {
        this.estado = "activo";
    }

    public void renovar(int mesesARenovar, double precioAlquilerMensual) {
        if (mesesARenovar > 0 && precioAlquilerMensual > 0) {
            this.fechaFin = this.fechaFin.plusMonths(mesesARenovar);
            this.cantidadMeses = this.cantidadMeses + mesesARenovar;
            this.precioAlquiler = precioAlquilerMensual;
            this.montoTotal = this.montoTotal + (precioAlquilerMensual * mesesARenovar);
            this.estado = "activo";
        }
    }

    public void finalizar() {
        this.estado = "finalizado";
    }

    public void modificarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void cambiarCliente(Cliente nuevoCliente) {
        this.cliente = nuevoCliente;
    }

    public void cambiarContainer(Container nuevoContainer) {
        this.container = nuevoContainer;
    }

    public void actualizarFechas(LocalDate nuevaFechaInicio, LocalDate nuevaFechaFin) {
        this.fechaInicio = nuevaFechaInicio;
        this.fechaFin = nuevaFechaFin;
        this.cantidadMeses = calcularCantidadMeses();
        this.montoTotal = calcularMontoTotal();
    }

    public void actualizarUbicacionInstalacion(String nuevaUbicacion) {
        this.ubicacionInstalacion = nuevaUbicacion;
    }

    public void actualizarPrecios(double nuevoPrecioAlquiler, double nuevoPrecioTraslado) {
        this.precioAlquiler = nuevoPrecioAlquiler;
        this.precioTraslado = nuevoPrecioTraslado;
        this.montoTotal = calcularMontoTotal();
    }    
    
    public boolean verificarVencimiento() {
        LocalDate fechaActual = LocalDate.now();
        return fechaFin.isBefore(fechaActual) && !estado.equalsIgnoreCase("finalizado");
    }

    public void mostrarDatos() {
        System.out.println("ID Alquiler: " + idAlquiler);
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("DNI cliente: " + cliente.getDni());
        System.out.println("Container: " + container.getNumero());
        System.out.println("Fecha inicio: " + fechaInicio);
        System.out.println("Fecha fin: " + fechaFin);
        System.out.println("Cantidad de meses: " + cantidadMeses);
        System.out.println("Precio alquiler: $" + precioAlquiler);
        System.out.println("Precio traslado: $" + precioTraslado);
        System.out.println("Monto total: $" + montoTotal);
        System.out.println("Estado: " + estado);
        System.out.println("Ubicacion de instalacion: " + ubicacionInstalacion);
    }
} //la clase Alquiler se utiliza LocalDate para representar las fechas de inicio y fin, ya que permite calcular y comparar fechas de forma simple dentro del prototipo Java.