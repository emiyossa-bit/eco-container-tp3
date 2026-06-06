package ecocontainer;

public abstract class Container {

    private int idContainer;
    private String numero;
    private String tipo;
    private double tamano;
    private String estado;
    private String ubicacionActual;

    public Container(int idContainer, String numero, String tipo, double tamano, String estado, String ubicacionActual) {
        this.idContainer = idContainer;
        this.numero = numero;
        this.tipo = tipo;
        this.tamano = tamano;
        this.estado = estado;
        this.ubicacionActual = ubicacionActual;
    }

    public int getIdContainer() {
        return idContainer;
    }

    public String getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public double getTamano() {
        return tamano;
    }

    public String getEstado() {
        return estado;
    }

    public String getUbicacionActual() {
        return ubicacionActual;
    }

    public boolean verificarDisponibilidad() {
        return estado.equalsIgnoreCase("libre") || estado.equalsIgnoreCase("a retirar");
    }
    public void actualizarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void actualizarUbicacion(String nuevaUbicacion) {
        this.ubicacionActual = nuevaUbicacion;
    }

    public void actualizarDatos(String numero, String tipo, double tamano, String ubicacionActual) {
        this.numero = numero;
        this.tipo = tipo;
        this.tamano = tamano;
        this.ubicacionActual = ubicacionActual;
    }

    public abstract String obtenerDescripcionUso();

    public void mostrarDatos() {
        System.out.println("ID Container: " + idContainer);
        System.out.println("Numero: " + numero);
        System.out.println("Tipo: " + tipo);
        System.out.println("Tamano: " + tamano + " metros");
        System.out.println("Estado: " + estado);
        System.out.println("Ubicacion actual: " + ubicacionActual);
        System.out.println("Uso: " + obtenerDescripcionUso());
    }
}