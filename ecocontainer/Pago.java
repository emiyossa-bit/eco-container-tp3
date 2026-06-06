package ecocontainer;

import java.time.LocalDate;

public class Pago {

    private int idPago;
    private Alquiler alquiler;
    private LocalDate fechaPago;
    private double montoTotal;
    private int mesesCubiertos;
    private String estadoPago;

    public Pago(int idPago, Alquiler alquiler, LocalDate fechaPago, double montoTotal, int mesesCubiertos, String estadoPago) {
        this.idPago = idPago;
        this.alquiler = alquiler;
        this.fechaPago = fechaPago;
        this.montoTotal = montoTotal;
        this.mesesCubiertos = mesesCubiertos;
        this.estadoPago = estadoPago;
    }

    public int getIdPago() {
        return idPago;
    }

    public Alquiler getAlquiler() {
        return alquiler;
    }

    public LocalDate getFechaPago() {
        return fechaPago;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public int getMesesCubiertos() {
        return mesesCubiertos;
    }

    public String getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(String estadoPago) {
        this.estadoPago = estadoPago;
    }

    public boolean validarPago() {
        return montoTotal > 0 && mesesCubiertos > 0;
    }

    public void registrarPago() {
        if (validarPago()) {
            this.estadoPago = "registrado";
        } else {
            this.estadoPago = "rechazado";
        }
    }

    public void mostrarDatos() {
        System.out.println("ID Pago: " + idPago);
        System.out.println("ID Alquiler: " + alquiler.getIdAlquiler());
        System.out.println("Cliente: " + alquiler.getCliente().getNombre());
        System.out.println("Container: " + alquiler.getContainer().getNumero());
        System.out.println("Fecha de pago: " + fechaPago);
        System.out.println("Monto total abonado: $" + montoTotal);
        System.out.println("Meses cubiertos: " + mesesCubiertos);
        System.out.println("Estado del pago: " + estadoPago);
    }
}