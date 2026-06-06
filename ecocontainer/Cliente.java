package ecocontainer;

public class Cliente {

    private int idCliente;
    private String nombre;
    private String dni;
    private String telefono;
    private String direccion;
    private String estadoCuenta;

    public Cliente(int idCliente, String nombre, String dni, String telefono, String direccion, String estadoCuenta) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.dni = dni;
        this.telefono = telefono;
        this.direccion = direccion;
        this.estadoCuenta = estadoCuenta;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getEstadoCuenta() {
        return estadoCuenta;
    }

    public void setEstadoCuenta(String estadoCuenta) {
        this.estadoCuenta = estadoCuenta;
    }

    public void actualizarDatos(String nombre, String telefono, String direccion) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    public boolean esMoroso() {
        return estadoCuenta.equalsIgnoreCase("moroso");
    }

    public void mostrarDatos() {
        System.out.println("ID Cliente: " + idCliente);
        System.out.println("Nombre: " + nombre);
        System.out.println("DNI: " + dni);
        System.out.println("Telefono: " + telefono);
        System.out.println("Direccion: " + direccion);
        System.out.println("Estado de cuenta: " + estadoCuenta);
    }
}