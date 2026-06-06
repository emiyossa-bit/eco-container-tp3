package ecocontainer;

public class ContainerDeposito extends Container {

    public ContainerDeposito(int idContainer, String numero, double tamano, String estado, String ubicacionActual) {
        super(idContainer, numero, "deposito", tamano, estado, ubicacionActual);
    }

    @Override
    public String obtenerDescripcionUso() {
        return "Container destinado al almacenamiento de materiales, herramientas o mercaderia.";
    }
}